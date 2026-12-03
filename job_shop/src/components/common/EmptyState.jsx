import React from "react";
import { Box, Paper, Typography } from "@mui/material";

export default function EmptyState({ icon, title, description, action = null }) {
  return (
    <Paper
      variant="outlined"
      sx={{
        p: 5,
        textAlign: "center",
        borderStyle: "dashed",
        borderRadius: 3,
      }}
    >
      {icon ? <Box sx={{ mb: 1.5, color: "text.secondary" }}>{icon}</Box> : null}
      <Typography variant="h6" fontWeight={700} gutterBottom>
        {title}
      </Typography>
      {description ? (
        <Typography variant="body2" color="text.secondary" sx={{ maxWidth: 460, mx: "auto", mb: action ? 2.5 : 0 }}>
          {description}
        </Typography>
      ) : null}
      {action}
    </Paper>
  );
}
