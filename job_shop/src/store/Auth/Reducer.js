import { getStoredToken, readStoredSession } from "../../api/client";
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

const storedToken = getStoredToken();
const storedSession = readStoredSession();

const initialState = {
  user: null,
  jwt: storedToken || null,
  token: storedToken || null,
  userId: storedSession?.userId || null,
  role: normalizeRole(storedSession?.role || ""),
  scopes: storedSession?.scopes || [],
  statusMessage: null,
  loading: false,
  error: null,
};

export const authReducer = (state = initialState, action) => {
  switch (action.type) {
    case AUTH_REQUEST:
    case LOGIN_USER_REQUEST:
    case REGISTER_USER_REQUEST:
    case GET_USER_PROFILE_REQUEST:
      return { ...state, loading: true, error: null, statusMessage: null };

    case LOGIN_USER_SUCCESS:
    case REGISTER_USER_SUCCESS: {
      const payload = action.payload;
      const token = typeof payload === "string" ? payload : payload?.token || null;
      return {
        ...state,
        loading: false,
        error: null,
        jwt: token,
        token,
        userId: payload?.userId ?? state.userId,
        role: normalizeRole(payload?.role ?? state.role),
        scopes: Array.isArray(payload?.scopes) ? payload.scopes : state.scopes,
      };
    }

    case AUTH_SUCCESS:
      return {
        ...state,
        loading: false,
        error: null,
        statusMessage: action.payload?.message || "Operation completed.",
      };

    case GET_USER_PROFILE_SUCCESS:
      return {
        ...state,
        loading: false,
        error: null,
        user: action.payload,
        userId: action.payload?.id ?? state.userId,
        role: normalizeRole(action.payload?.role ?? state.role),
      };

    case CLEAR_AUTH_ERROR:
      return { ...state, error: null, statusMessage: null };

    case LOGOUT:
      return {
        user: null,
        jwt: null,
        token: null,
        userId: null,
        role: "",
        scopes: [],
        statusMessage: null,
        loading: false,
        error: null,
      };

    case AUTH_FAILURE:
    case LOGIN_USER_FAILURE:
    case REGISTER_USER_FAILURE:
    case GET_USER_PROFILE_FAILURE:
      return { ...state, loading: false, error: action.payload };

    default:
      return state;
  }
};
