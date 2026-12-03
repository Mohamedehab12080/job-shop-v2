import React, { useEffect, useState } from "react";
import { Avatar, Box } from "@mui/material";
import { fileApi } from "../../api/fileApi";
import { extractFileFid } from "../../utils/fileHelpers";

/**
 * Renders an image either from an external/data URL or via an authenticated
 * GET /api/v1/files/{fid}/download Blob fetch when `src` is a backend FID or download path.
 */
export default function AuthenticatedFileImage({
  src,
  alt = "",
  variant = "rounded",
  sx = {},
  className = "",
  fallbackText = "",
}) {
  const [objectUrl, setObjectUrl] = useState(null);
  const fid = extractFileFid(src);

  useEffect(() => {
    let cancelled = false;
    let activeUrl = null;

    if (!fid) {
      setObjectUrl(null);
      return undefined;
    }

    fileApi
      .fetchFileBlob(fid)
      .then((blob) => {
        if (cancelled) return;
        activeUrl = window.URL.createObjectURL(blob);
        setObjectUrl(activeUrl);
      })
      .catch(() => {
        if (!cancelled) setObjectUrl(null);
      });

    return () => {
      cancelled = true;
      if (activeUrl) {
        window.URL.revokeObjectURL(activeUrl);
      }
    };
  }, [fid]);

  const resolvedSrc = fid ? objectUrl : src || undefined;

  if (variant === "avatar") {
    return (
      <Avatar src={resolvedSrc} alt={alt} sx={sx} className={className}>
        {!resolvedSrc ? fallbackText : null}
      </Avatar>
    );
  }

  if (!resolvedSrc) {
    return null;
  }

  return (
    <Box
      component="img"
      src={resolvedSrc}
      alt={alt}
      className={className}
      sx={{ objectFit: "cover", borderRadius: 2, ...sx }}
    />
  );
}
