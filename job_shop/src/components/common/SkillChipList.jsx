import React from "react";
import { Chip, Stack } from "@mui/material";

export default function SkillChipList({
  items = [],
  matched = false,
  missing = false,
  emptyLabel = null,
}) {
  if (!Array.isArray(items) || items.length === 0) {
    return emptyLabel ? <Chip size="small" variant="outlined" label={emptyLabel} /> : null;
  }

  let color = "default";
  let variant = "outlined";
  if (matched) {
    color = "success";
    variant = "filled";
  } else if (missing) {
    color = "warning";
    variant = "outlined";
  }

  return (
    <Stack direction="row" flexWrap="wrap" gap={0.75}>
      {items.map((item, idx) => {
        const label =
          typeof item === "string"
            ? item
            : item?.title || item?.skillTitleEn || item?.skillName || item?.name || `#${idx + 1}`;
        return <Chip key={`${label}-${idx}`} size="small" color={color} variant={variant} label={label} />;
      })}
    </Stack>
  );
}
