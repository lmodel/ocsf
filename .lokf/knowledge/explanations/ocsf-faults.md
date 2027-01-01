---
type: Explanation
id: https://w3id.org/lmodel/ocsf/knowledge/explanations/ocsf-faults
genre: explanation
title: What OCSF's files get wrong
description: "Three things in OCSF 1.10.0 that needed a decision: the misspelled class `event_log_actvity`, `patch_state`'s constraint on paths, which OCSF's validator fails on every such event, and one reference address with a stray `href='`."
about:
  - https://w3id.org/lmodel/ocsf/knowledge/references/ocsf-schema
sources:
  - id: about.md
    resource: docs/about.md
    title: What OCSF's files get wrong
  - id: test_coverage.py
    resource: tests/test_coverage.py
    title: test_the_faults_this_schema_works_around_are_still_there and test_the_one_bad_address_is_ocsfs
generated:
  by: process:ktl-librarian
  at: "2027-01-01T13:57:16Z"
status: draft
verified:
  - by: process:ktl-librarian
    at: "2026-11-05T01:45:03Z"
---

# What OCSF's files get wrong

Three things in OCSF 1.10.0 needed a decision, and `tests/test_coverage.py` holds each, so a new edition that clears one fails a test.[^test_coverage.py]

These are the three:[^about.md]

- `event_log_activity.json` spells its class's name `event_log_actvity`;
- `patch_state`'s `at_least_one` names paths, which OCSF's validator looks up as one key, so it fails every such event;
- `email_activity.json` writes one reference address with a stray `href='`.

[^about.md]: docs/about.md, What OCSF's files get wrong
[^test_coverage.py]: tests/test_coverage.py, test_the_faults_this_schema_works_around_are_still_there and test_the_one_bad_address_is_ocsfs
