import React, { useEffect, useMemo, useState } from "react";
import { NavLink, Outlet, useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import {
  AppBar,
  Badge,
  Box,
  Chip,
  Divider,
  Drawer,
  IconButton,
  List,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Stack,
  Toolbar,
  Tooltip,
  Typography,
  Button,
} from "@mui/material";
import {
  AdminPanelSettings,
  AssignmentTurnedIn,
  AutoAwesome,
  Brightness4,
  Brightness7,
  Business,
  Explore,
  Logout as LogoutIcon,
  Menu as MenuIcon,
  NotificationsNone,
  PersonOutline,
  Search,
  WorkOutline,
} from "@mui/icons-material";
import { Logout } from "../../store/Auth/Action";
import { fetchNotifications } from "../../store/notification/notificationSlice";
import { useThemeMode } from "../../context/ThemeContext";
import { ROLES, getRoleLabel, normalizeRole } from "../../utils/rbac";
import AuthenticatedFileImage from "../common/AuthenticatedFileImage";
import RightDiscoveryRail from "./RightDiscoveryRail";

const DRAWER_WIDTH = 256;

export default function AppLayout({ children }) {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [mobileOpen, setMobileOpen] = useState(false);
  const { mode, toggleTheme } = useThemeMode();

  const auth = useSelector((state) => state.auth);
  const unreadCount = useSelector((state) => state.notifications?.unreadCount || 0);
  const role = normalizeRole(auth.role || auth.user?.role);

  useEffect(() => {
    if (auth.token || auth.jwt) {
      dispatch(fetchNotifications({ unreadOnly: false, page: 0, size: 15 }));
    }
  }, [auth.token, auth.jwt, dispatch]);

  const navItems = useMemo(() => {
    const items = [
      { to: "/", label: "Discover Feed", icon: <Explore fontSize="small" />, end: true },
      { to: "/posts/search", label: "Search Jobs", icon: <Search fontSize="small" /> },
    ];

    if (role === ROLES.JOB_SEEKER) {
      items.push(
        { to: "/recommendations", label: "AI Career Studio", icon: <AutoAwesome fontSize="small" /> },
        { to: "/applications", label: "My Applications", icon: <AssignmentTurnedIn fontSize="small" /> },
        { to: "/seeker/profile", label: "Seeker & CVs", icon: <WorkOutline fontSize="small" /> }
      );
    }

    if (role === ROLES.COMPANY_ADMIN) {
      items.push({
        to: "/company/dashboard",
        label: "Company Hub",
        icon: <Business fontSize="small" />,
      });
    }

    if (role === ROLES.EMPLOYER) {
      items.push({
        to: "/employer/workspace",
        label: "Employer Desk",
        icon: <Business fontSize="small" />,
      });
    }

    if (role === ROLES.ADMIN) {
      items.push({
        to: "/admin/catalog",
        label: "Catalog & AI",
        icon: <AdminPanelSettings fontSize="small" />,
      });
    }

    items.push(
      { to: "/notifications", label: "Notifications", icon: <NotificationsNone fontSize="small" />, badge: unreadCount },
      { to: "/profile", label: "Account Profile", icon: <PersonOutline fontSize="small" /> }
    );

    return items;
  }, [role, unreadCount]);

  const handleLogout = () => {
    dispatch(Logout());
    navigate("/signin", { replace: true });
  };

  const drawerContent = (
    <Box className="flex h-full flex-col justify-between p-4">
      <Box>
        <Stack direction="row" alignItems="center" spacing={1.5} sx={{ px: 1, py: 1.5, mb: 2 }}>
          <Box
            sx={{
              width: 36,
              height: 36,
              borderRadius: 2.5,
              bgcolor: "primary.main",
              color: "primary.contrastText",
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              fontWeight: 800,
              fontSize: 18,
            }}
          >
            J
          </Box>
          <Box>
            <Typography variant="subtitle1" fontWeight={800} lineHeight={1.1}>
              JobShop
            </Typography>
            <Typography variant="caption" color="text.secondary">
              {getRoleLabel(role)}
            </Typography>
          </Box>
        </Stack>

        <List disablePadding sx={{ display: "flex", flexDirection: "column", gap: 0.5 }}>
          {navItems.map((item) => (
            <ListItemButton
              key={item.to}
              component={NavLink}
              to={item.to}
              end={Boolean(item.end)}
              onClick={() => setMobileOpen(false)}
              sx={{
                borderRadius: 2.5,
                py: 1,
                "&.active": {
                  bgcolor: "primary.main",
                  color: "primary.contrastText",
                  "& .MuiListItemIcon-root": { color: "inherit" },
                },
              }}
            >
              <ListItemIcon sx={{ minWidth: 36, color: "text.secondary" }}>
                {item.badge ? (
                  <Badge badgeContent={item.badge} color="error" max={99}>
                    {item.icon}
                  </Badge>
                ) : (
                  item.icon
                )}
              </ListItemIcon>
              <ListItemText
                primary={item.label}
                primaryTypographyProps={{ fontSize: 14, fontWeight: 600 }}
              />
            </ListItemButton>
          ))}
        </List>
      </Box>

      <Box>
        <Divider sx={{ my: 2 }} />
        <Stack direction="row" alignItems="center" spacing={1.5} sx={{ px: 1, mb: 1.5 }}>
          <AuthenticatedFileImage
            variant="avatar"
            src={auth.user?.picture}
            alt={auth.user?.userName || "User"}
            fallbackText={(auth.user?.userName || "U")[0]?.toUpperCase()}
            sx={{ width: 38, height: 38 }}
          />
          <Box sx={{ minWidth: 0, flex: 1 }}>
            <Typography variant="body2" fontWeight={700} noWrap>
              {auth.user?.userName || "Account"}
            </Typography>
            <Typography variant="caption" color="text.secondary" noWrap display="block">
              {auth.user?.email || ""}
            </Typography>
          </Box>
        </Stack>
        <Button
          fullWidth
          variant="outlined"
          color="inherit"
          size="small"
          startIcon={<LogoutIcon fontSize="small" />}
          onClick={handleLogout}
          sx={{ borderRadius: 2 }}
        >
          Sign Out
        </Button>
      </Box>
    </Box>
  );

  return (
    <Box sx={{ display: "flex", minHeight: "100vh", bgcolor: "background.default" }}>
      {/* Desktop Left Navigation Rail */}
      <Box
        component="nav"
        aria-label="Primary navigation"
        sx={{ width: { md: DRAWER_WIDTH }, flexShrink: { md: 0 } }}
      >
        <Drawer
          variant="temporary"
          open={mobileOpen}
          onClose={() => setMobileOpen(false)}
          ModalProps={{ keepMounted: true }}
          sx={{
            display: { xs: "block", md: "none" },
            "& .MuiDrawer-paper": { width: DRAWER_WIDTH },
          }}
        >
          {drawerContent}
        </Drawer>
        <Drawer
          variant="permanent"
          open
          sx={{
            display: { xs: "none", md: "block" },
            "& .MuiDrawer-paper": {
              width: DRAWER_WIDTH,
              borderRight: 1,
              borderColor: "divider",
              bgcolor: "background.paper",
            },
          }}
        >
          {drawerContent}
        </Drawer>
      </Box>

      {/* Main Content Shell */}
      <Box sx={{ flex: 1, display: "flex", flexDirection: "column", minWidth: 0 }}>
        <AppBar
          position="sticky"
          elevation={0}
          color="inherit"
          sx={{
            borderBottom: 1,
            borderColor: "divider",
            bgcolor: "background.paper",
          }}
        >
          <Toolbar sx={{ justifyContent: "space-between", gap: 2 }}>
            <Stack direction="row" alignItems="center" spacing={1}>
              <IconButton
                onClick={() => setMobileOpen(true)}
                aria-label="Open navigation menu"
                sx={{ display: { md: "none" } }}
              >
                <MenuIcon />
              </IconButton>
              <Chip
                size="small"
                color="primary"
                variant="outlined"
                label={getRoleLabel(role)}
                sx={{ fontWeight: 600 }}
              />
            </Stack>

            <Stack direction="row" alignItems="center" spacing={1}>
              <Tooltip title="Notifications">
                <IconButton
                  onClick={() => navigate("/notifications")}
                  aria-label="View notifications"
                >
                  <Badge badgeContent={unreadCount} color="error" max={99}>
                    <NotificationsNone />
                  </Badge>
                </IconButton>
              </Tooltip>

              <Tooltip title={`Switch to ${mode === "dark" ? "light" : "dark"} mode`}>
                <IconButton onClick={toggleTheme} aria-label="Toggle color theme">
                  {mode === "dark" ? <Brightness7 /> : <Brightness4 />}
                </IconButton>
              </Tooltip>
            </Stack>
          </Toolbar>
        </AppBar>

        <Box
          component="main"
          sx={{
            flex: 1,
            p: { xs: 2, sm: 3 },
            display: "flex",
            gap: 3,
            maxWidth: 1400,
            width: "100%",
            mx: "auto",
          }}
        >
          <Box sx={{ flex: 1, minWidth: 0 }}>{children || <Outlet />}</Box>
          <Box
            component="aside"
            aria-label="Discovery rail"
            sx={{ width: 300, flexShrink: 0, display: { xs: "none", xl: "block" } }}
          >
            <RightDiscoveryRail />
          </Box>
        </Box>
      </Box>
    </Box>
  );
}
