import { createTheme } from "@mui/material/styles";

/** Creates the unified light/dark Material UI theme paired with Tailwind utility classes. */
export function createJobShopTheme(mode = "light") {
  const isDark = mode === "dark";

  return createTheme({
    palette: {
      mode,
      primary: {
        main: isDark ? "#3b82f6" : "#2563eb",
        contrastText: "#ffffff",
      },
      secondary: {
        main: isDark ? "#6366f1" : "#4f46e5",
      },
      success: {
        main: isDark ? "#10b981" : "#059669",
      },
      warning: {
        main: isDark ? "#f59e0b" : "#d97706",
      },
      error: {
        main: isDark ? "#ef4444" : "#dc2626",
      },
      background: {
        default: isDark ? "#090d16" : "#f8fafc",
        paper: isDark ? "#111827" : "#ffffff",
      },
      divider: isDark ? "#1f2937" : "#e2e8f0",
      text: {
        primary: isDark ? "#f8fafc" : "#0f172a",
        secondary: isDark ? "#94a3b8" : "#475569",
      },
    },
    shape: {
      borderRadius: 12,
    },
    typography: {
      fontFamily: [
        "Inter",
        "-apple-system",
        "BlinkMacSystemFont",
        '"Segoe UI"',
        "Roboto",
        "sans-serif",
      ].join(","),
      button: {
        textTransform: "none",
        fontWeight: 600,
      },
    },
    components: {
      MuiButton: {
        defaultProps: {
          disableElevation: true,
        },
        styleOverrides: {
          root: {
            borderRadius: 10,
            paddingInline: 16,
          },
        },
      },
      MuiPaper: {
        styleOverrides: {
          root: {
            backgroundImage: "none",
          },
        },
      },
    },
  });
}
