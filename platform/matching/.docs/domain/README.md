# Matching module — Domains & Errors

- **Module Prefix:** `27`

| ID | Enum Constant | Destination |
|---|---|---|
| `2701` | `MATCHING` | `jobshop.platform.matching.matching` |
| `2702` | `AI_RECOMMENDATION` | `jobshop.platform.matching.ai` |

## Deterministic Formula (Thesis Eq. 3.1)

$$R(u,p) = \frac{|S_{match}| + |Q_{match}|}{|S_{match}| + |Q_{match}| + |S_{rem}| + |Q_{rem}|}$$

- `MatchPercentage(u,p) = floor(R(u,p) * 100)`
- Ranked descending via integer key `(int)(-ratio * 10000)` and deduplicated by `postId` via `LinkedHashMap`.

## Target Error Codes
- `MATCHING-0001` (`400`): Empty skills payload supplied to recommendation request.
- `AI_RECOMMENDATION-0001` (`503`): AI microservice unavailable (triggers graceful fallback to deterministic matching when enabled; complements `lib/ai-adapter` `AIErrors`).
