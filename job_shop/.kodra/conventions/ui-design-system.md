# UI Design System Conventions

`job_shop_front_end` pairs Material UI v5 (`@mui/material`) and Tailwind CSS v3 into a crisp, modern, enterprise light/dark workspace (`Inter` / system sans + balanced whitespace + high-contrast hierarchy).

## 1. Visual Tokens

| Token | Light Mode | Dark Mode | Usage |
|---|---|---|---|
| Background Canvas | `#f8fafc` (`slate-50`) | `#090d16` | Page background |
| Surface / Card | `#ffffff` (`1px solid #e2e8f0`) | `#111827` (`1px solid #1f2937`) | Cards, modals, nav rail |
| Primary Accent | `#2563eb` (Royal Blue) | `#3b82f6` | Primary CTAs, active nav, links |
| Secondary / AI Accent | `#4f46e5` (Indigo) | `#6366f1` | AI matching scores, predictions |
| Success | `#059669` (`>=50%` eligible / accepted) | `#10b981` | Compatibility pass, matched skills |
| Warning | `#d97706` (gap warning / pending) | `#f59e0b` | Pending review, skill gaps |
| Danger | `#dc2626` (ineligible / rejected) | `#ef4444` | Delete actions, rejection, missing requirements |

## 2. UX & Layout Rules

- **Three-part desktop shell (`AppLayout`):** Persistent 260px left navigation rail (collapsible drawer on `< md`), sticky top bar (global search + notification bell unread badge + theme switcher + user avatar menu), responsive main content column (`max-w-6xl`).
- **Explicit States Everywhere:** Every async screen handles Loading (skeleton/progress), Error (`Alert` with `ErrorVTO.message` + retry action), Empty (`EmptyState` icon + next CTA), and Success (`ToastContext`).
- **Accessible Interactive Controls:** All clickable cards/icons use `<button>` or MUI `<Button>` / `<IconButton>` with descriptive `aria-label`s. Zero bare `<div onClick>` navigation hacks.
- **Cohesive Styling:** Never mix Bootstrap CSS with Tailwind/MUI modals; rely solely on MUI v5 components styled with MUI `sx` tokens and Tailwind utility classes.
