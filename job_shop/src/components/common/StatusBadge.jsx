import React from "react";
import { Chip } from "@mui/material";

const STATUS_STYLE = {
  ACCEPTED: { color: "success", label: "Accepted" },
  ELIGIBLE: { color: "success", label: "Eligible" },
  ACTIVE: { color: "success", label: "Active" },
  OPEN: { color: "success", label: "Open" },
  PENDING: { color: "warning", label: "Pending" },
  REJECTED: { color: "error", label: "Rejected" },
  INELIGIBLE: { color: "error", label: "Below 50% Gate" },
  CLOSED: { color: "default", label: "Closed" },
  WITHDRAWN: { color: "default", label: "Withdrawn" },
};

export default function StatusBadge({ status, label, size = "small", sx = {} }) {
  const key = String(status || "").toUpperCase();
  const mapped = STATUS_STYLE[key] || { color: "default", label: status || "Unknown" };

  return (
    <Chip
      size={size}
      color={mapped.color}
      variant={mapped.color === "default" ? "outlined" : "filled"}
      label={label || mapped.label}
      sx={{ fontWeight: 600, ...sx }}
    />
  );
}
