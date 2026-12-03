import axios from "axios";
import { normalizeApiError } from "./errorNormalizer";

export const API_BASE_URL =
  process.env.REACT_APP_API_BASE_URL || "http://localhost:8089";

export const TOKEN_STORAGE_KEY = "jwt";
export const SESSION_STORAGE_KEY = "jobshop_session";
export const LANG_STORAGE_KEY = "jobshop_lang";

let unauthorizedHandler = null;

/** Registers a callback triggered once when a protected endpoint responds with HTTP 401. */
export function setUnauthorizedHandler(handler) {
  unauthorizedHandler = handler;
}

export function getStoredToken() {
  return localStorage.getItem(TOKEN_STORAGE_KEY) || "";
}

export function getStoredLanguage() {
  return localStorage.getItem(LANG_STORAGE_KEY) || "EN";
}

export function persistSession(authResponse) {
  if (!authResponse) return;
  const token = authResponse.token || authResponse.jwt;
  if (token) {
    localStorage.setItem(TOKEN_STORAGE_KEY, token);
  }
  const session = {
    userId: authResponse.userId || null,
    email: authResponse.email || null,
    userName: authResponse.userName || null,
    role: authResponse.role || null,
    scopes: Array.isArray(authResponse.scopes) ? authResponse.scopes : [],
  };
  localStorage.setItem(SESSION_STORAGE_KEY, JSON.stringify(session));
}

export function readStoredSession() {
  try {
    const raw = localStorage.getItem(SESSION_STORAGE_KEY);
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

export function clearStoredSession() {
  localStorage.removeItem(TOKEN_STORAGE_KEY);
  localStorage.removeItem(SESSION_STORAGE_KEY);
}

/** Filters undefined/null/empty-string query values cleanly. */
export function cleanParams(params = {}) {
  return Object.fromEntries(
    Object.entries(params).filter(
      ([, v]) => v !== undefined && v !== null && v !== ""
    )
  );
}

export const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

apiClient.interceptors.request.use((config) => {
  const token = getStoredToken();
  const lang = getStoredLanguage();
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  } else {
    delete config.headers.Authorization;
  }
  config.headers["Accept-Language"] = lang;
  return config;
});

apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    const status = error?.response?.status;
    const reqUrl = error?.config?.url || "";
    const isAuthPublic = reqUrl.includes("/api/v1/auth/");
    if (status === 401 && !isAuthPublic && typeof unauthorizedHandler === "function") {
      clearStoredSession();
      unauthorizedHandler(normalizeApiError(error, getStoredLanguage()));
    }
    return Promise.reject(normalizeApiError(error, getStoredLanguage()));
  }
);

export async function unwrap(promise) {
  const response = await promise;
  return response.data;
}
