# Module documentation (`.docs`)

Adapted directly from PIMS [`module-docs.md`](D:\Projects\comments\.algoora\kodra\conventions\module-docs.md). Every business module in `platform/<module>/` documents what it does today (and its target mapping / open concerns) inside `platform/<module>/.docs/`.

## 1. Structure

```
platform/<module>/.docs/
├── README.md                        entry point linking root files and subfolders
├── <module>-configs.md              properties read by the module (only if applicable)
├── <module>-dependencies.md         in-repo and third-party dependencies
├── <module>-history.json            scan history (date, commit, notes)
├── api/
│   └── README.md                    endpoints grouped by tag (current + target REST path, auth, request/response)
├── database/
│   ├── <module>-sql-structure.md    tables, columns, PKs, FKs, and Mermaid ERD
│   └── <module>-entity.md           JPA entities, inheritance, relations, and Mermaid class diagram
├── domain/
│   └── README.md                    module prefix, domains, events, errors, and event data Mermaid classDiagram
├── sequence-diagram/
│   └── README.md                    Mermaid sequence diagrams for key service workflows
└── review/
    ├── README.md                    index of all concerns (id, status, severity, title)
    └── <NN>-<short-title>.md        one file per bug, security issue, or convention conflict
```

## 2. Rules

- **Ground every statement in observed code**: cite actual file paths, class names, method signatures, SQL tables, and line numbers observed during the scan.
- **Never copy secret values**: reference the property or file/line where a hardcoded secret exists, never the secret string itself.
- **No empty placeholder blocks**: omit sections that do not apply to a module rather than writing "None".
- **Concern status tags**: every `review/<NN>-*.md` starts with `[Pending]`, `[Approved As is]`, or `[Resolved]` plus Severity (`High` / `Medium` / `Low`) and Confidence (`High` / `Medium` / `Low`).
- **Keep docs synchronized**: whenever a refactoring phase or feature changes a module's code, update its `.docs/` and mark resolved concerns `[Resolved]`.
