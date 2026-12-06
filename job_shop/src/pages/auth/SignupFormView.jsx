import React, { useEffect, useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import { useFormik } from "formik";
import * as Yup from "yup";
import {
  Autocomplete,
  Box,
  Button,
  FormControl,
  FormControlLabel,
  FormLabel,
  Grid,
  Radio,
  RadioGroup,
  Stack,
  TextField,
  ToggleButton,
  ToggleButtonGroup,
  Typography,
} from "@mui/material";
import { CloudUpload } from "@mui/icons-material";
import { FILE_DOMAINS, companyApi, fileApi, jobSeekerApi, userApi } from "../../api";
import {
  getUserProfile,
  registerCompanyUser,
  registerJobSeekerUser,
} from "../../store/Auth/Action";
import { useToast } from "../../context/ToastContext";
import { validateFileForDomain } from "../../utils/fileHelpers";

const signupSchema = Yup.object({
  userName: Yup.string().min(2, "Username too short").required("Username is required"),
  email: Yup.string().email("Enter a valid email").required("Email is required"),
  password: Yup.string().min(6, "At least 6 characters").required("Password is required"),
  accountType: Yup.string().oneOf(["jobSeeker", "company"]).required(),
  companyName: Yup.string().when("accountType", {
    is: "company",
    then: (s) => s.required("Company name is required"),
    otherwise: (s) => s.notRequired(),
  }),
});

export default function SignupFormView({ onSuccess }) {
  const dispatch = useDispatch();
  const auth = useSelector((state) => state.auth);
  const { showSuccess, showError } = useToast();
  const [locations, setLocations] = useState([]);
  const [pendingAvatar, setPendingAvatar] = useState(null);
  const [uploadingAvatar, setUploadingAvatar] = useState(false);

  useEffect(() => {
    userApi
      .findAllLocationValues()
      .then((vals) => setLocations(Array.isArray(vals) ? vals : []))
      .catch(() => setLocations([]));
  }, []);

  const formik = useFormik({
    initialValues: {
      accountType: "jobSeeker",
      userName: "",
      firstName: "",
      lastName: "",
      companyName: "",
      email: "",
      password: "",
      address: "",
      gender: "M",
      phone: "",
      linkedin: "",
    },
    validationSchema: signupSchema,
    onSubmit: async (values) => {
      const contacts = [];
      if (values.phone.trim()) contacts.push(values.phone.trim());
      if (values.linkedin.trim()) contacts.push(values.linkedin.trim());

      const common = {
        userName: values.userName.trim(),
        firstName: values.firstName.trim() || undefined,
        lastName: values.lastName.trim() || undefined,
        email: values.email.trim(),
        password: values.password,
        address: values.address.trim() || undefined,
        gender: values.accountType === "jobSeeker" ? values.gender : undefined,
        contacts,
      };

      const action =
        values.accountType === "company"
          ? registerCompanyUser({ ...common, companyName: values.companyName.trim() })
          : registerJobSeekerUser(common);

      const res = await dispatch(action);
      if (!res.ok) {
        if (res.error?.fieldErrors) {
          formik.setErrors(res.error.fieldErrors);
        }
        return;
      }

      // Persist companyName on CompanyAdmin record immediately when signing up as company.
      if (values.accountType === "company" && values.companyName.trim()) {
        try {
          await companyApi.updateMyCompany({
            companyName: values.companyName.trim(),
            address: values.address.trim() || undefined,
          });
        } catch {
          // CompanyHub auto-provisions lazily if this best-effort update fails
        }
      }

      // Upload avatar only after signup returns an authenticated JWT session.
      if (pendingAvatar) {
        setUploadingAvatar(true);
        try {
          const uploaded = await fileApi.uploadFile(FILE_DOMAINS.USER_AVATAR, pendingAvatar);
          if (uploaded?.fid) {
            if (values.accountType === "jobSeeker") {
              await jobSeekerApi.updateMyPicture(uploaded.fid);
            } else {
              await userApi.updateCurrentUser({ picture: uploaded.fid });
            }
            await dispatch(getUserProfile());
          }
        } catch (err) {
          showError(err?.message || "Account created, but avatar upload failed.");
        } finally {
          setUploadingAvatar(false);
        }
      }

      showSuccess("Account created successfully! Check your inbox if email verification is enabled.");
      if (typeof onSuccess === "function") onSuccess(res.data);
    },
  });

  const handleAvatarSelect = (event) => {
    const file = event.target.files?.[0];
    if (!file) return;
    const check = validateFileForDomain(file, FILE_DOMAINS.USER_AVATAR);
    if (!check.valid) {
      showError(check.error);
      return;
    }
    setPendingAvatar(file);
  };

  return (
    <form onSubmit={formik.handleSubmit} noValidate>
      <Stack spacing={2}>
        <ToggleButtonGroup
          exclusive
          fullWidth
          size="small"
          color="primary"
          value={formik.values.accountType}
          onChange={(_, val) => val && formik.setFieldValue("accountType", val)}
        >
          <ToggleButton value="jobSeeker">Job Seeker</ToggleButton>
          <ToggleButton value="company">Company Admin</ToggleButton>
        </ToggleButtonGroup>

        <Grid container spacing={1.5}>
          <Grid item xs={12} sm={6}>
            <TextField
              fullWidth
              size="small"
              label="Username"
              name="userName"
              value={formik.values.userName}
              onChange={formik.handleChange}
              error={Boolean(formik.touched.userName && formik.errors.userName)}
              helperText={formik.touched.userName && formik.errors.userName}
            />
          </Grid>
          <Grid item xs={12} sm={6}>
            <TextField
              fullWidth
              size="small"
              label="Email"
              name="email"
              type="email"
              value={formik.values.email}
              onChange={formik.handleChange}
              error={Boolean(formik.touched.email && formik.errors.email)}
              helperText={formik.touched.email && formik.errors.email}
            />
          </Grid>
          <Grid item xs={12} sm={6}>
            <TextField
              fullWidth
              size="small"
              label="First Name"
              name="firstName"
              value={formik.values.firstName}
              onChange={formik.handleChange}
            />
          </Grid>
          <Grid item xs={12} sm={6}>
            <TextField
              fullWidth
              size="small"
              label="Last Name"
              name="lastName"
              value={formik.values.lastName}
              onChange={formik.handleChange}
            />
          </Grid>
        </Grid>

        {formik.values.accountType === "company" ? (
          <TextField
            fullWidth
            size="small"
            label="Company Name"
            name="companyName"
            value={formik.values.companyName}
            onChange={formik.handleChange}
            error={Boolean(formik.touched.companyName && formik.errors.companyName)}
            helperText={formik.touched.companyName && formik.errors.companyName}
          />
        ) : null}

        <TextField
          fullWidth
          size="small"
          label="Password"
          name="password"
          type="password"
          value={formik.values.password}
          onChange={formik.handleChange}
          error={Boolean(formik.touched.password && formik.errors.password)}
          helperText={formik.touched.password && formik.errors.password}
        />

        <Autocomplete
          freeSolo
          options={locations}
          value={formik.values.address}
          onInputChange={(_, val) => formik.setFieldValue("address", val)}
          renderInput={(params) => (
            <TextField {...params} size="small" label="City / Location" fullWidth />
          )}
        />

        <Grid container spacing={1.5}>
          <Grid item xs={12} sm={6}>
            <TextField
              fullWidth
              size="small"
              label="Phone (optional)"
              name="phone"
              value={formik.values.phone}
              onChange={formik.handleChange}
            />
          </Grid>
          <Grid item xs={12} sm={6}>
            <TextField
              fullWidth
              size="small"
              label="LinkedIn URL (optional)"
              name="linkedin"
              value={formik.values.linkedin}
              onChange={formik.handleChange}
            />
          </Grid>
        </Grid>

        {formik.values.accountType === "jobSeeker" ? (
          <FormControl>
            <FormLabel sx={{ fontSize: 12 }}>Gender</FormLabel>
            <RadioGroup
              row
              name="gender"
              value={formik.values.gender}
              onChange={formik.handleChange}
            >
              <FormControlLabel value="M" control={<Radio size="small" />} label="Male" />
              <FormControlLabel value="F" control={<Radio size="small" />} label="Female" />
            </RadioGroup>
          </FormControl>
        ) : null}

        <Box>
          <Button
            component="label"
            size="small"
            variant="outlined"
            startIcon={<CloudUpload />}
            disabled={uploadingAvatar}
          >
            {uploadingAvatar
              ? "Uploading..."
              : pendingAvatar
              ? `Avatar selected (${pendingAvatar.name})`
              : "Select Avatar (Optional)"}
            <input hidden type="file" accept=".jpg,.jpeg,.png,.webp" onChange={handleAvatarSelect} />
          </Button>
          {pendingAvatar ? (
            <Button size="small" color="inherit" onClick={() => setPendingAvatar(null)} sx={{ ml: 1 }}>
              Clear
            </Button>
          ) : null}
          <Typography variant="caption" color="text.secondary" sx={{ ml: 1.5 }}>
            PNG/JPG/WEBP up to 5 MB
          </Typography>
        </Box>

        <Button
          type="submit"
          fullWidth
          variant="contained"
          size="large"
          disabled={auth.loading || uploadingAvatar}
        >
          {auth.loading || uploadingAvatar ? "Creating account..." : "Create Account"}
        </Button>
      </Stack>
    </form>
  );
}
