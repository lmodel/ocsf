---
type: GlossaryTerm
id: https://w3id.org/lmodel/ocsf/knowledge/glossary/adapt-copy
title: Adapt copy
description: "An adapt copy: the copy of a published LinkML schema that `lokf adapt` writes so that it can sit beside LOKF's `lokf.yaml` in a domain schema, with its chosen roots on `Concept`."
relatedTo:
  - https://w3id.org/lmodel/ocsf/knowledge/datasets/adapt-copy
sources:
  - id: project.justfile
    resource: project.justfile
    title: the comment above the recipes
generated:
  by: process:ktl-librarian
  at: "2027-01-01T13:57:16Z"
status: draft
---

# Adapt copy

`lokf adapt` copies a schema so that a bundle can use its classes as concept types. It re-roots the classes named with `--root` on LOKF's `Concept`, and renames the keys LOKF also defines with the prefix named by `--prefix`, keeping their IRIs.[^project.justfile]

[^project.justfile]: project.justfile, the comment above the recipes
