import React, { useCallback, useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import {
  Alert,
  Box,
  Button,
  Chip,
  CircularProgress,
  Dialog,
  DialogContent,
  DialogTitle,
  Divider,
  Grid,
  IconButton,
  MenuItem,
  Paper,
  Stack,
  Tab,
  Tabs,
  TextField,
  Typography,
} from "@mui/material";
import { Add, CloudUpload, Delete, Edit, PersonAdd, PersonRemove } from "@mui/icons-material";
import { FILE_DOMAINS, fileApi, userApi } from "../../api";
import { getUserProfile } from "../../store/Auth/Action";
import { useToast } from "../../context/ToastContext";
import { validateFileForDomain } from "../../utils/fileHelpers";
import { getRoleLabel } from "../../utils/rbac";
import AuthenticatedFileImage from "../../components/common/AuthenticatedFileImage";
import PageHeader from "../../components/common/PageHeader";

export default function UserProfilePage() {
  const { userId } = useParams();
  const navigate = useNavigate();
  const dispatch = useDispatch();
  const auth = useSelector((state) => state.auth);
  const { showSuccess, showError } = useToast();

  const [profile, setProfile] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [contactsModalOpen, setContactsModalOpen] = useState(false);
  const [contactRows, setContactRows] = useState([]);
  const [editModalOpen, setEditModalOpen] = useState(false);
  const [savingProfile, setSavingProfile] = useState(false);
  const [uploadingPicture, setUploadingPicture] = useState(false);
  const [accountForm, setAccountForm] = useState({
    userName: "",
    firstName: "",
    lastName: "",
    address: "",
    gender: "",
  });
  const [followModal, setFollowModal] = useState({ open: false, tab: 0, followers: [], followings: [] });

  const loadProfile = useCallback(async () => {
    setLoading(true);
    setError("");
    try {
      const data = userId ? await userApi.getUserById(userId) : await userApi.getCurrentUser();
      setProfile(data);
    } catch (err) {
      setError(err?.message || "Failed to load profile.");
    } finally {
      setLoading(false);
    }
  }, [userId]);

  useEffect(() => {
    loadProfile();
  }, [loadProfile]);

  const isOwn = !userId || profile?.reqUser || Number(userId) === Number(auth.userId);

  const openProfileEditor = () => {
    setAccountForm({
      userName: profile?.userName || "",
      firstName: profile?.firstName || "",
      lastName: profile?.lastName || "",
      address: profile?.address || "",
      gender: profile?.gender || "",
    });
    setEditModalOpen(true);
  };

  const handleSaveAccountProfile = async (e) => {
    e.preventDefault();
    setSavingProfile(true);
    try {
      const updated = await userApi.updateCurrentUser({
        userName: accountForm.userName.trim() || profile?.userName,
        firstName: accountForm.firstName.trim(),
        lastName: accountForm.lastName.trim(),
        address: accountForm.address.trim(),
        gender: accountForm.gender || undefined,
      });
      setProfile(updated);
      dispatch(getUserProfile());
      setEditModalOpen(false);
      showSuccess("Account profile updated.");
    } catch (err) {
      showError(err?.message || "Could not update account profile.");
    } finally {
      setSavingProfile(false);
    }
  };

  const handlePictureUpload = async (e) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const check = validateFileForDomain(file, FILE_DOMAINS.USER_AVATAR);
    if (!check.valid) {
      showError(check.error);
      return;
    }
    setUploadingPicture(true);
    try {
      const uploaded = await fileApi.uploadFile(FILE_DOMAINS.USER_AVATAR, file);
      if (uploaded?.fid) {
        const updated = await userApi.updateCurrentUser({ picture: uploaded.fid });
        setProfile(updated);
        dispatch(getUserProfile());
        showSuccess("Profile photo updated.");
      }
    } catch (err) {
      showError(err?.message || "Photo upload failed.");
    } finally {
      setUploadingPicture(false);
    }
  };

  const openContactsEditor = () => {
    const raw = profile?.contacts;
    const entries = Array.isArray(raw) ? raw : Object.values(raw || {});
    setContactRows(entries.length ? [...entries] : [""]);
    setContactsModalOpen(true);
  };

  const handleSaveContacts = async () => {
    const list = contactRows.map((c) => String(c || "").trim()).filter(Boolean);
    try {
      const updated = await userApi.updateContacts(list);
      setProfile(updated);
      dispatch(getUserProfile());
      setContactsModalOpen(false);
      showSuccess("Contacts updated.");
    } catch (err) {
      showError(err?.message || "Could not update contacts.");
    }
  };

  const handleToggleFollow = async () => {
    if (!profile?.id) return;
    try {
      const res = await userApi.toggleFollow(profile.id);
      setProfile((prev) => ({
        ...prev,
        followed: res.followed,
        followersCount: res.followersCount,
      }));
    } catch (err) {
      showError(err?.message || "Failed to toggle follow.");
    }
  };

  const openConnections = async (tabIdx) => {
    if (!profile?.id) return;
    try {
      const [followers, followings] = await Promise.all([
        userApi.getFollowers(profile.id),
        userApi.getFollowings(profile.id),
      ]);
      setFollowModal({
        open: true,
        tab: tabIdx,
        followers: Array.isArray(followers) ? followers : [],
        followings: Array.isArray(followings) ? followings : [],
      });
    } catch (err) {
      showError(err?.message || "Could not load connections.");
    }
  };

  if (loading) {
    return (
      <Box className="flex justify-center py-16">
        <CircularProgress />
      </Box>
    );
  }

  if (error || !profile) {
    return <Alert severity="error">{error || "Profile unavailable."}</Alert>;
  }

  const contactsList = Array.isArray(profile.contacts)
    ? profile.contacts
    : Object.values(profile.contacts || {});

  return (
    <Box>
      <PageHeader
        title="Account Profile"
        subtitle={`${profile.userName} · ${getRoleLabel(profile.role)}`}
        actions={
          isOwn ? (
            <Stack direction="row" spacing={1}>
              <Button variant="contained" startIcon={<Edit />} onClick={openProfileEditor}>
                Edit Account
              </Button>
              <Button variant="outlined" startIcon={<Edit />} onClick={openContactsEditor}>
                Edit Contacts
              </Button>
            </Stack>
          ) : (
            <Button
              variant={profile.followed ? "outlined" : "contained"}
              startIcon={profile.followed ? <PersonRemove /> : <PersonAdd />}
              onClick={handleToggleFollow}
            >
              {profile.followed ? "Following" : "Follow"}
            </Button>
          )
        }
      />

      <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
        <Grid container spacing={3} alignItems="center">
          <Grid item>
            <Stack spacing={1} alignItems="center">
              <AuthenticatedFileImage
                variant="avatar"
                src={profile.picture}
                alt={profile.userName}
                fallbackText={(profile.userName || "U")[0]?.toUpperCase()}
                sx={{ width: 88, height: 88, fontSize: 28 }}
              />
              {isOwn ? (
                <Button
                  component="label"
                  size="small"
                  variant="text"
                  startIcon={<CloudUpload />}
                  disabled={uploadingPicture}
                >
                  {uploadingPicture ? "Uploading..." : "Change Photo"}
                  <input hidden type="file" accept=".jpg,.jpeg,.png,.webp" onChange={handlePictureUpload} />
                </Button>
              ) : null}
            </Stack>
          </Grid>
          <Grid item xs>
            <Stack direction="row" alignItems="center" spacing={1.5} flexWrap="wrap">
              <Typography variant="h5" fontWeight={800}>
                {[profile.firstName, profile.lastName].filter(Boolean).join(" ") || profile.userName}
              </Typography>
              <Chip size="small" label={getRoleLabel(profile.role)} color="primary" />
              {profile.isEnabled ? <Chip size="small" label="Verified" color="success" variant="outlined" /> : null}
            </Stack>
            <Typography variant="body2" color="text.secondary" sx={{ mt: 0.5 }}>
              @{profile.userName} · {profile.email}
            </Typography>
            {profile.address ? (
              <Typography variant="body2" color="text.secondary">
                Location: {profile.address}
              </Typography>
            ) : null}
            {profile.gender ? (
              <Typography variant="body2" color="text.secondary">
                Gender: {profile.gender === "M" ? "Male" : profile.gender === "F" ? "Female" : profile.gender}
              </Typography>
            ) : null}

            <Stack direction="row" spacing={2} sx={{ mt: 2 }}>
              <Button size="small" onClick={() => openConnections(0)}>
                <strong>{profile.followersCount ?? 0}</strong>&nbsp;Followers
              </Button>
              <Button size="small" onClick={() => openConnections(1)}>
                <strong>{profile.followingsCount ?? 0}</strong>&nbsp;Following
              </Button>
            </Stack>
          </Grid>
        </Grid>

        <Divider sx={{ my: 3 }} />

        <Typography variant="subtitle1" fontWeight={700} gutterBottom>
          Contact Channels
        </Typography>
        {contactsList.length === 0 ? (
          <Typography variant="body2" color="text.secondary">
            No contacts added yet.
          </Typography>
        ) : (
          <Stack direction="row" flexWrap="wrap" gap={1}>
            {contactsList.map((val, idx) => (
              <Chip key={`${val}-${idx}`} label={val} variant="outlined" />
            ))}
          </Stack>
        )}
      </Paper>

      <Dialog open={editModalOpen} onClose={() => setEditModalOpen(false)} fullWidth maxWidth="sm">
        <DialogTitle fontWeight={700}>Edit Account Profile</DialogTitle>
        <DialogContent>
          <form onSubmit={handleSaveAccountProfile}>
            <Stack spacing={2} sx={{ mt: 1 }}>
              <TextField
                required
                fullWidth
                size="small"
                label="Username"
                value={accountForm.userName}
                onChange={(e) => setAccountForm((p) => ({ ...p, userName: e.target.value }))}
              />
              <Stack direction={{ xs: "column", sm: "row" }} spacing={1.5}>
                <TextField
                  fullWidth
                  size="small"
                  label="First Name"
                  value={accountForm.firstName}
                  onChange={(e) => setAccountForm((p) => ({ ...p, firstName: e.target.value }))}
                />
                <TextField
                  fullWidth
                  size="small"
                  label="Last Name"
                  value={accountForm.lastName}
                  onChange={(e) => setAccountForm((p) => ({ ...p, lastName: e.target.value }))}
                />
              </Stack>
              <TextField
                fullWidth
                size="small"
                label="Location / Address"
                value={accountForm.address}
                onChange={(e) => setAccountForm((p) => ({ ...p, address: e.target.value }))}
              />
              <TextField
                select
                fullWidth
                size="small"
                label="Gender"
                value={accountForm.gender}
                onChange={(e) => setAccountForm((p) => ({ ...p, gender: e.target.value }))}
              >
                <MenuItem value="">Not Specified</MenuItem>
                <MenuItem value="M">Male</MenuItem>
                <MenuItem value="F">Female</MenuItem>
              </TextField>
              <Stack direction="row" justifyContent="flex-end" spacing={1} sx={{ pt: 1 }}>
                <Button color="inherit" onClick={() => setEditModalOpen(false)}>
                  Cancel
                </Button>
                <Button type="submit" variant="contained" disabled={savingProfile}>
                  {savingProfile ? "Saving..." : "Save Account"}
                </Button>
              </Stack>
            </Stack>
          </form>
        </DialogContent>
      </Dialog>

      <Dialog open={contactsModalOpen} onClose={() => setContactsModalOpen(false)} fullWidth maxWidth="sm">
        <DialogTitle fontWeight={700}>Update Contacts</DialogTitle>
        <DialogContent>
          <Stack spacing={1.5} sx={{ mt: 1 }}>
            {contactRows.map((val, idx) => (
              <Stack key={idx} direction="row" spacing={1} alignItems="center">
                <TextField
                  fullWidth
                  size="small"
                  label={`Contact #${idx + 1}`}
                  placeholder="Phone, LinkedIn URL, or handle"
                  value={val}
                  onChange={(e) =>
                    setContactRows((prev) =>
                      prev.map((r, i) => (i === idx ? e.target.value : r))
                    )
                  }
                />
                <IconButton
                  color="error"
                  aria-label="Remove contact"
                  onClick={() => setContactRows((prev) => prev.filter((_, i) => i !== idx))}
                >
                  <Delete />
                </IconButton>
              </Stack>
            ))}
            <Button
              size="small"
              startIcon={<Add />}
              onClick={() => setContactRows((prev) => [...prev, ""])}
              sx={{ alignSelf: "flex-start" }}
            >
              Add Contact
            </Button>
            <Stack direction="row" justifyContent="flex-end" spacing={1} sx={{ pt: 1 }}>
              <Button color="inherit" onClick={() => setContactsModalOpen(false)}>
                Cancel
              </Button>
              <Button variant="contained" onClick={handleSaveContacts}>
                Save Contacts
              </Button>
            </Stack>
          </Stack>
        </DialogContent>
      </Dialog>

      <Dialog
        open={followModal.open}
        onClose={() => setFollowModal((prev) => ({ ...prev, open: false }))}
        fullWidth
        maxWidth="xs"
      >
        <Tabs
          value={followModal.tab}
          onChange={(_, tab) => setFollowModal((prev) => ({ ...prev, tab }))}
          variant="fullWidth"
        >
          <Tab label={`Followers (${followModal.followers.length})`} />
          <Tab label={`Following (${followModal.followings.length})`} />
        </Tabs>
        <DialogContent>
          <Stack spacing={1.5}>
            {(followModal.tab === 0 ? followModal.followers : followModal.followings).map((u) => (
              <Stack
                key={u.id}
                direction="row"
                alignItems="center"
                spacing={1.5}
                sx={{ cursor: "pointer" }}
                onClick={() => {
                  setFollowModal((prev) => ({ ...prev, open: false }));
                  navigate(`/users/${u.id}`);
                }}
              >
                <AuthenticatedFileImage
                  variant="avatar"
                  src={u.picture}
                  alt={u.userName}
                  fallbackText={(u.userName || "U")[0]?.toUpperCase()}
                  sx={{ width: 34, height: 34 }}
                />
                <Box>
                  <Typography variant="body2" fontWeight={600}>
                    {u.userName}
                  </Typography>
                  <Typography variant="caption" color="text.secondary">
                    {getRoleLabel(u.role)}
                  </Typography>
                </Box>
              </Stack>
            ))}
          </Stack>
        </DialogContent>
      </Dialog>
    </Box>
  );
}
