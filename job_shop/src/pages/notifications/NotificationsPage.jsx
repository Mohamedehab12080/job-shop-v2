import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import {
  Alert,
  Box,
  Button,
  Chip,
  CircularProgress,
  Paper,
  Stack,
  ToggleButton,
  ToggleButtonGroup,
  Typography,
} from "@mui/material";
import { DoneAll, NotificationsActive } from "@mui/icons-material";
import {
  fetchNotifications,
  markAllNotificationsRead,
  markNotificationRead,
} from "../../store/notification/notificationSlice";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";

export default function NotificationsPage() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [unreadOnly, setUnreadOnly] = useState(false);
  const { items, unreadCount, loading, error } = useSelector((state) => state.notifications);

  useEffect(() => {
    dispatch(fetchNotifications({ unreadOnly, page: 0, size: 30 }));
  }, [unreadOnly, dispatch]);

  const handleOpen = async (item) => {
    if (!item.isRead) {
      await dispatch(markNotificationRead(item.id));
    }
    if (item.targetUrl) {
      navigate(item.targetUrl);
    }
  };

  return (
    <Box>
      <PageHeader
        title="Notifications"
        subtitle={`${unreadCount} unread alert${unreadCount === 1 ? "" : "s"} across your recruitment activity.`}
        actions={
          <Button
            variant="outlined"
            startIcon={<DoneAll />}
            disabled={unreadCount === 0}
            onClick={() => dispatch(markAllNotificationsRead())}
          >
            Mark All Read
          </Button>
        }
      />

      <ToggleButtonGroup
        exclusive
        size="small"
        value={unreadOnly ? "unread" : "all"}
        onChange={(_, v) => v && setUnreadOnly(v === "unread")}
        sx={{ mb: 2.5 }}
      >
        <ToggleButton value="all">All</ToggleButton>
        <ToggleButton value="unread">Unread Only</ToggleButton>
      </ToggleButtonGroup>

      {error?.message ? (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error.message}
        </Alert>
      ) : null}

      {loading ? (
        <Box className="flex justify-center py-12">
          <CircularProgress />
        </Box>
      ) : items.length === 0 ? (
        <EmptyState
          icon={<NotificationsActive fontSize="large" />}
          title={unreadOnly ? "All caught up!" : "No notifications yet"}
          description="Application decisions, candidate submissions, and account updates appear here."
        />
      ) : (
        <Stack spacing={1.5}>
          {items.map((n) => (
            <Paper
              key={n.id}
              variant="outlined"
              sx={{
                p: 2.25,
                borderRadius: 2.5,
                borderColor: n.isRead ? "divider" : "primary.main",
                bgcolor: n.isRead ? "background.paper" : "action.hover",
              }}
            >
              <Stack direction={{ xs: "column", sm: "row" }} justifyContent="space-between" spacing={1.5}>
                <Box>
                  <Stack direction="row" alignItems="center" spacing={1}>
                    <Typography fontWeight={n.isRead ? 600 : 800}>{n.title}</Typography>
                    {!n.isRead ? <Chip size="small" color="primary" label="New" /> : null}
                  </Stack>
                  <Typography variant="body2" color="text.secondary" sx={{ mt: 0.5 }}>
                    {n.message}
                  </Typography>
                  {n.createdOn ? (
                    <Typography variant="caption" color="text.secondary" display="block" sx={{ mt: 0.75 }}>
                      {new Date(n.createdOn).toLocaleString()}
                    </Typography>
                  ) : null}
                </Box>

                <Stack direction="row" spacing={1} alignItems="center">
                  {!n.isRead ? (
                    <Button
                      size="small"
                      variant="outlined"
                      onClick={() => dispatch(markNotificationRead(n.id))}
                    >
                      Mark Read
                    </Button>
                  ) : null}
                  {n.targetUrl ? (
                    <Button size="small" variant="contained" onClick={() => handleOpen(n)}>
                      Open
                    </Button>
                  ) : null}
                </Stack>
              </Stack>
            </Paper>
          ))}
        </Stack>
      )}
    </Box>
  );
}
