# Change Log

## 2027-01-01

* **Changed**: facts that named OCSF 1.9.0 now name OCSF 1.10.0, since `docs/about.md`, `docs/index.md`, `upstream/README.md`, `scripts/check_upstream_release.py` and `scripts/check_real_events.py` moved to it in commit f74de72 (2026-12-16): the upstream tag, commit and release date, the event class count, the compiled file's name, the validator's API address, and the SSH logon example's `ocsf_version`.
* **Changed**: two of OCSF 1.9.0's five faults are fixed in OCSF 1.10.0, the missing `log_file` attribute on `event_log_actvity` and the `datetime_t` regex example; three remain, per `docs/about.md` and `tests/test_coverage.py`.
* **Changed**: the shared-word counts with lmodel/uco, lmodel/stix and lmodel/attack now read 52, 42 and 42; `tests/upstream/shared-keys.json` lists one or two more for each since OCSF 1.10.0 added attributes.
* **Changed**: the adapt copy renames LOKF's keys with a prefix, not a fold; `project.justfile`'s comment names `--prefix` and no `--fold` flag exists.
* **Changed**: the release no longer carries a Copilot skill zip; `SECURITY.md` now names two assets, the adapt copy and the bundle zip.
* **Changed**: the librarian's schedule fires every day, not just Mondays; `knowledge-librarian.yaml`'s header comment names `KNOWLEDGE_LIBRARIAN_DAY` and the repository's numeric ID as what picks the weekday a scheduled run goes ahead on.
* **Changed**: the sync workflow now runs daily, not weekly; `knowledge-sync.yaml`'s header comment says it reads the ktl pin each day.

## 2026-11-15

* **Changed**: sources and text follow the move of `.github/release` to `.release`.
* **Changed**: The concepts that state the project's Python floor or its test matrix say 3.11, since the project no longer supports Python 3.10.
* **Changed**: The knowledge website workflow and the documentation site describe the Hugo build and the `site.toml` redirects that replaced the Astro ones.
* **Changed**: The concepts that cite the knowledge website describe the Hugo site that replaced the Astro one, set by `website/site.toml`.

## 2026-11-06

* **Changed**: `lokf.yaml` and `ocsf.yaml` moved into `.lokf/schema/`, where KTL v0.62.0 keeps a sidecar's schema files, and the concepts that name them follow.

## 2026-11-05

* **Prose**: reworded 8 concept bodies in plain English. No fact, link, number or frontmatter changed.
* **Changed**: the D3FEND term list also lists the OCSF addresses D3FEND's own file names.
* **Changed**: the mappings explanation says D3FEND's own links also give a mapping.

## 2026-11-04

* **Changed**: two references name their address in the frontmatter, not in the description.
* **Changed**: four concepts now cite the test or rules file they name as a source.
* **Added**: Documentation site.
* **Added**: Knowledge librarian (knowledge-librarian.yaml).
* **Added**: Knowledge registrar (knowledge-registrar.yaml).
* **Added**: Knowledge release (knowledge-release.yaml).
* **Added**: Knowledge sync (knowledge-sync.yaml).
* **Added**: Knowledge website (knowledge-website.yaml).
* **Added**: Lint and docs (lint-and-docs.yaml).
* **Added**: Semantic release (semantic-release.yml).
* **Added**: Build and test (main.yaml).
* **Added**: Upstream watch (upstream-watch.yaml).
* **Added**: ocsf LinkML schema.
* **Added**: Core module.
* **Added**: Objects module.
* **Added**: Event class modules.
* **Added**: Generated artefacts.
* **Added**: Example data.
* **Added**: Samples from OCSF's server.
* **Added**: Verdicts on real events.
* **Added**: Copy of the upstream.
* **Added**: The schema's adapt copy.
* **Added**: Neighbours' adapt copies.
* **Added**: D3FEND term list.
* **Added**: Numbers stay numbers.
* **Added**: Profiles and what JSON Schema cannot see.
* **Added**: A data type's regex.
* **Added**: How the schema is written.
* **Added**: What OCSF leaves open.
* **Added**: Rules beyond JSON Schema.
* **Added**: Mappings.
* **Added**: Python models.
* **Added**: RDF.
* **Added**: What OCSF's files get wrong.
* **Added**: What the schema does not cover.
* **Added**: Adapt copy.
* **Added**: Event class.
* **Added**: Category.
* **Added**: Object.
* **Added**: Attribute dictionary.
* **Added**: Profile.
* **Added**: Sibling.
* **Added**: Extension.
* **Added**: Regenerate and test.
* **Added**: Release.
* **Added**: Move to another edition.
* **Added**: Validate an event.
* **Added**: Check real events.
* **Added**: AI covenant.
* **Added**: Security policy.
* **Added**: Licence and attribution.
* **Added**: OCSF schema repository.
* **Added**: OCSF schema compiler.
* **Added**: OCSF's event validator.
* **Added**: OCSF examples repository.
* **Added**: MITRE D3FEND.
* **Added**: Knowledge sources map.
* **Added**: A logon over SSH.
* **Removal**: the sidecar's first example service.
* **Removal**: the sidecar's second example service.
* **Initialization**: Scaffolded the LOKF bundle for ocsf with placeholder
  services. Real concepts to follow.
