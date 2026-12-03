import "./App.css";
import { useEffect } from "react";
import { Route, Routes } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { Brightness4, Brightness7 } from "@mui/icons-material";
import { IconButton, Tooltip } from "@mui/material";
import Home from "./HomePage/Home";
import Authentication from "./Authentication/Authentication";
import RequestReset from "./Authentication/RequestReset";
import ResetPassword from "./Authentication/ResetPassword";
import { getUserProfile, Logout } from "../store/Auth/Action";
import { getStoredToken, setUnauthorizedHandler } from "../api";
import { useThemeMode } from "../context/ThemeContext";
import { useToast } from "../context/ToastContext";

function App() {
  const dispatch = useDispatch();
  const auth = useSelector((state) => state.auth);
  const token = auth.token || auth.jwt || getStoredToken();
  const { mode, toggleTheme } = useThemeMode();
  const { showError } = useToast();

  useEffect(() => {
    setUnauthorizedHandler((err) => {
      dispatch(Logout());
      showError(err?.message || "Your session expired. Please sign in again.");
    });
    return () => setUnauthorizedHandler(null);
  }, [dispatch, showError]);

  useEffect(() => {
    if (token && !auth.user) {
      dispatch(getUserProfile());
    }
  }, [token, auth.user, dispatch]);

  return (
    <div className={`app ${mode}`}>
      <header className="app-header">
        <Tooltip title={`Switch to ${mode === "dark" ? "light" : "dark"} mode`}>
          <IconButton
            onClick={toggleTheme}
            aria-label="Toggle color theme"
            size="small"
            sx={{ m: 1 }}
          >
            {mode === "dark" ? <Brightness7 /> : <Brightness4 />}
          </IconButton>
        </Tooltip>
        <Routes>
          <Route path="/reset-password/:token" element={<ResetPassword />} />
          <Route path="/request-reset" element={<RequestReset />} />
          <Route path="/*" element={auth.user ? <Home /> : <Authentication />} />
        </Routes>
      </header>
    </div>
  );
}

export default App;
