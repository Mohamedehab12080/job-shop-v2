import {
  authApi,
  clearStoredSession,
  companyApi,
  getStoredToken,
  jobSeekerApi,
  persistSession,
  readStoredSession,
  userApi,
} from "../../api";
import { normalizeRole } from "../../utils/rbac";
import {
  AUTH_FAILURE,
  AUTH_REQUEST,
  AUTH_SUCCESS,
  CLEAR_AUTH_ERROR,
  GET_USER_PROFILE_FAILURE,
  GET_USER_PROFILE_REQUEST,
  GET_USER_PROFILE_SUCCESS,
  LOGIN_USER_FAILURE,
  LOGIN_USER_REQUEST,
  LOGIN_USER_SUCCESS,
  LOGOUT,
  REGISTER_USER_FAILURE,
  REGISTER_USER_REQUEST,
  REGISTER_USER_SUCCESS,
} from "./ActionType";

function buildSessionPayload(authResponse) {
  const token = authResponse?.token || authResponse?.jwt || "";
  const stored = readStoredSession();
  return {
    token,
    userId: authResponse?.userId ?? stored?.userId ?? null,
    email: authResponse?.email ?? stored?.email ?? null,
    userName: authResponse?.userName ?? stored?.userName ?? null,
    role: normalizeRole(authResponse?.role ?? stored?.role ?? ""),
    scopes: Array.isArray(authResponse?.scopes)
      ? authResponse.scopes
      : stored?.scopes || [],
  };
}

export const clearAuthError = () => ({ type: CLEAR_AUTH_ERROR });

export const loginUser = (loginData) => async (dispatch) => {
  dispatch({ type: LOGIN_USER_REQUEST });
  try {
    const data = await authApi.signin(loginData);
    persistSession(data);
    const session = buildSessionPayload(data);
    dispatch({ type: LOGIN_USER_SUCCESS, payload: session });
    await dispatch(getUserProfile());
    return { ok: true, data: session };
  } catch (error) {
    dispatch({ type: LOGIN_USER_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const registerJobSeekerUser = (registerData) => async (dispatch) => {
  dispatch({ type: REGISTER_USER_REQUEST });
  try {
    const data = await authApi.signupJobSeeker(registerData);
    if (data?.token) {
      persistSession(data);
    }
    const session = buildSessionPayload(data);
    dispatch({ type: REGISTER_USER_SUCCESS, payload: session });
    if (data?.token) {
      await dispatch(getUserProfile());
    }
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: REGISTER_USER_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const registrerCompanyUser = (registerData) => async (dispatch) => {
  dispatch({ type: REGISTER_USER_REQUEST });
  try {
    const data = await authApi.signupCompany(registerData);
    if (data?.token) {
      persistSession(data);
    }
    const session = buildSessionPayload(data);
    dispatch({ type: REGISTER_USER_SUCCESS, payload: session });
    if (data?.token) {
      await dispatch(getUserProfile());
    }
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: REGISTER_USER_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const registerCompanyUser = registrerCompanyUser;

export const verifyEmailAction = (token) => async (dispatch) => {
  dispatch({ type: AUTH_REQUEST });
  try {
    const data = await authApi.verifyEmail(token);
    dispatch({ type: AUTH_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: AUTH_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const requestPasswordResetAction = (email) => async (dispatch) => {
  dispatch({ type: AUTH_REQUEST });
  try {
    const data = await authApi.requestPasswordReset(email);
    dispatch({ type: AUTH_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: AUTH_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const sendMailVerificationPassword = (payload) =>
  requestPasswordResetAction(typeof payload === "string" ? payload : payload?.email);

export const confirmPasswordResetAction = (token, newPassword) => async (dispatch) => {
  dispatch({ type: AUTH_REQUEST });
  try {
    const data = await authApi.confirmPasswordReset(token, newPassword);
    dispatch({ type: AUTH_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: AUTH_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const getUserProfile = () => async (dispatch) => {
  const token = getStoredToken();
  if (!token) return { ok: false, error: null };

  dispatch({ type: GET_USER_PROFILE_REQUEST });
  try {
    const user = await userApi.getCurrentUser();
    const stored = readStoredSession();
    const mergedUser = {
      ...user,
      role: normalizeRole(user?.role || stored?.role || ""),
      scopes: stored?.scopes || [],
    };
    dispatch({ type: GET_USER_PROFILE_SUCCESS, payload: mergedUser });
    return { ok: true, data: mergedUser };
  } catch (error) {
    dispatch({ type: GET_USER_PROFILE_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const getCompanyUserProfile = () => async (dispatch) => {
  dispatch({ type: GET_USER_PROFILE_REQUEST });
  try {
    const data = await companyApi.getMyCompany();
    dispatch({ type: GET_USER_PROFILE_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: GET_USER_PROFILE_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const getJobSeekerUserProfile = () => async (dispatch) => {
  dispatch({ type: GET_USER_PROFILE_REQUEST });
  try {
    const data = await jobSeekerApi.getMyProfile();
    dispatch({ type: GET_USER_PROFILE_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    dispatch({ type: GET_USER_PROFILE_FAILURE, payload: error });
    return { ok: false, error };
  }
};

export const Logout = () => (dispatch) => {
  clearStoredSession();
  dispatch({ type: LOGOUT });
};
