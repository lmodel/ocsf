---
type: Service
id: https://w3id.org/lmodel/ocsf/knowledge/workflows/knowledge-librarian
genre: reference
title: Knowledge librarian (knowledge-librarian.yaml)
description: The sidecar's scheduled agent run that keeps the bundle in step with the repository and opens a pull request for a person to review. It is inert until `KNOWLEDGE_LIBRARIAN_ENABLED` is `true`.
resource: .github/workflows/knowledge-librarian.yaml
references:
  - https://w3id.org/lmodel/ocsf/knowledge/playbooks/knowledge-sources
sources:
  - id: knowledge-librarian.yaml
    resource: .github/workflows/knowledge-librarian.yaml
    title: the header comment
generated:
  by: process:ktl-librarian
  at: "2027-01-01T13:57:16Z"
status: draft
---

# Knowledge librarian (knowledge-librarian.yaml)

The schedule fires every day, and a scheduled run goes ahead on the one weekday this repository's own `KNOWLEDGE_LIBRARIAN_DAY` names, or else the one its numeric ID picks, or by hand. It never pushes to the default branch and never merges. It stays inert until `KNOWLEDGE_LIBRARIAN_ENABLED` is `true`.[^knowledge-librarian.yaml]

Its `refresh` job runs the agent with a read-only token and no git credentials. Only its `publish` job, which runs no agent code, can push a branch and open the pull request.[^knowledge-librarian.yaml]

[^knowledge-librarian.yaml]: .github/workflows/knowledge-librarian.yaml, the header comment
