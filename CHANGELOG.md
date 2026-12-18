# Changelog

All notable changes to this project are documented here. The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

The `v0.0.0` tag is a baseline, not a release: it marks where versioning starts so the first real release is `0.1.0` rather than `1.0.0`. The schema stays below 1.0.0 until its shape settles, so a breaking change bumps the minor version. See [CONTRIBUTING.md](CONTRIBUTING.md#releasing-maintainers).

## [Unreleased]

### Changed

- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.78.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.77.0...v0.78.0).**

## [0.3.0] - 2026-12-16

### Changed

- **The schema renders OCSF [1.10.0](https://github.com/ocsf/ocsf-schema/releases/tag/1.10)**, with its DNS Zone Transfer Activity class, seven new objects, the `physical_site` profile and 91 new attributes.
- **The JSON Schema checks Event Log Activity's `at_least_one`**, since OCSF 1.10.0 names `file` there in place of the missing `log_file`.
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.75.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.73.0...v0.75.0).** The release changed `.github/workflows/knowledge-registrar.yaml`, `.github/workflows/knowledge-librarian.yaml`, `.github/workflows/knowledge-release.yaml`, `.github/workflows/knowledge-sync.yaml`, `.lokf/scripts/knowledge-conventions.sh`, `.lokf/scripts/knowledge-conventions.py`, `.lokf/scripts/knowledge-preflight.sh`, `.lokf/scripts/knowledge-apply.py`, `.lokf/scripts/knowledge-report.sh`, `.lokf/scripts/knowledge-sync.sh`, `.lokf/justfile`, `website/assets/css/site.css`, `website/assets/js/site.js`, `website/content/browse/_content.gotmpl`, `website/hugo.toml`, `website/layouts/_partials/icon.html`, `website/layouts/_partials/nav-key.html`, `website/layouts/_partials/pager.html`, `website/layouts/_partials/sidebar.html`, `website/layouts/_partials/vendor.html`, `website/layouts/baseof.html`, `website/layouts/browse/section.html`, `website/layouts/home.html`, `website/layouts/home.llms.txt`, `website/pyproject.toml`, `website/scripts/prepare.sh`, `website/scripts/vendor.sh`, `website/uv.lock`, `.github/workflows/knowledge-website.yaml`, `website/assets/js/browse-worker.js`, `website/assets/js/browse.js`, `website/layouts/_partials/browse-classes.html`, `website/layouts/_partials/browse-named.html`, `website/layouts/_partials/quick-start.html`, `website/layouts/browse/page.html` and `website/scripts/data-db.py` here.
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.76.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.75.0...v0.76.0).** The release changed `.lokf/scripts/knowledge-preflight.sh`, `.lokf/scripts/knowledge-sync.sh`, `website/.gitignore`, `website/hugo.toml`, `website/layouts/_markup/render-codeblock-mermaid.html`, `website/layouts/_partials/vendor.html`, `website/scripts/build.sh`, `website/scripts/prepare.sh`, `website/scripts/vendor.sh` and `.github/workflows/knowledge-website.yaml` here.
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.77.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.76.0...v0.77.0).** The release changed `.github/workflows/knowledge-librarian.yaml`, `.github/PULL_REQUEST_TEMPLATE/knowledge-sync.md`, `.lokf/scripts/knowledge-preflight.sh` and `.lokf/scripts/knowledge-sync.sh` here. The sync also wrote the template over a local edit of `.github/workflows/knowledge-website.yaml`.

## [0.2.5] - 2026-12-09

### Fixed

- **The shell lint runs the runner image's shellcheck instead of downloading one.**
- **Base Event and Remediation Activity list their subclasses' class and category numbers after their own, so the SHACL shapes accept a subclass event.**

### Changed

- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.73.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.71.0...v0.73.0), which mends the failing daily sync and brings the new website style.**

## [0.2.4] - 2026-11-30

### Fixed

- **An upstream-watch report too long for an issue is cut below GitHub's limit, and the whole report goes on the run's summary page.**

### Changed

- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.71.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.66.0...v0.71.0).** The release changed `.github/workflows/knowledge-registrar.yaml`, `.github/workflows/knowledge-librarian.yaml`, `.github/workflows/knowledge-release.yaml`, `.github/workflows/knowledge-sync.yaml`, `.github/PULL_REQUEST_TEMPLATE/knowledge-sync.md`, `.lokf/scripts/knowledge-conventions.sh`, `.lokf/scripts/knowledge-conventions.py`, `.lokf/scripts/knowledge-preflight.sh`, `.lokf/scripts/knowledge-provenance.sh`, `.lokf/scripts/knowledge-feedback.sh`, `.lokf/scripts/knowledge-apply.py`, `.lokf/scripts/knowledge-report.sh`, `.lokf/scripts/knowledge-sync.sh`, `.lokf/m365/ktl-docent-m365.md`, `.lokf/justfile`, `website/assets/css/site.css`, `website/assets/js/graph.js`, `website/assets/js/site.js`, `website/content/_content.gotmpl`, `website/content/knowledge/_content.gotmpl`, `website/.gitignore`, `website/hugo.toml`, `website/layouts/_markup/render-blockquote.html`, `website/layouts/_markup/render-codeblock-mermaid.html`, `website/layouts/_markup/render-heading.html`, `website/layouts/_markup/render-link.html`, `website/layouts/_partials/gendoc.html`, `website/layouts/_partials/heroes.html`, `website/layouts/_partials/icon.html`, `website/layouts/_partials/markdown-file.html`, `website/layouts/_partials/nav-key.html`, `website/layouts/_partials/route.html`, `website/layouts/_partials/schema-file.html`, `website/layouts/_partials/sidebar.html`, `website/layouts/_partials/tools.html`, `website/layouts/_partials/vendor.html`, `website/layouts/baseof.html`, `website/layouts/health.html`, `website/layouts/home.badge.json`, `website/layouts/home.llms.txt`, `website/layouts/page.atom.xml`, `website/layouts/page.html`, `website/layouts/schema/section.html`, `website/pyproject.toml`, `website/scripts/build.sh`, `website/scripts/clean-html.py`, `website/scripts/prepare.sh`, `website/uv.lock`, `.github/workflows/knowledge-website.yaml`, `website/layouts/_partials/own.html`, `website/layouts/_partials/spec.html`, `website/scripts/check-svg.py`, `website/scripts/lokf-export.py`, `website/scripts/site-values.py`, `website/scripts/uv-env.sh` and `website/scripts/vendor.sh` here.

## [0.2.3] - 2026-11-16

### Fixed

- **Each GitHub release carries its changelog section as its body**: semantic-release asks for the notes again after the changelog commit, and `changelog-release.mjs notes` now answers with the promoted section instead of the empty Unreleased one.

## [0.2.2] - 2026-11-15

### Changed

- **The release tools are in `.release/`**, outside `.github/`, where Dependabot's pull requests for them were refused.

## [0.2.1] - 2026-11-15

### Added

- **`scorecard.yml` publishes this repository's OpenSSF Scorecard.**
- **The README shows the CI, licence, OpenSSF Scorecard and KTL scorecard badges.**
- **`codeql.yml` scans the Python, the JavaScript and the workflows with CodeQL.**

### Changed

- **The knowledge website is built with Hugo from the ktl-website templates**, set by `website/site.toml`, in place of the Astro site.
- **The project requires Python 3.11 or later**, since Python 3.10's support ended in October 2026.

### Security

- **The sidecar copies are at Knowledge Trust Ladder [v0.66.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/blob/v0.66.0/CHANGELOG.md), and `.lokf/pyproject.toml` pins `ktl==0.66.0`**, which the librarian installs its skill from.

## [0.2.0] - 2026-11-07

### Added

- **The schema as RDF Turtle and the merged schema**, in `project/rdf/` and `project/linkml/`, from `just gen-rdf` and `just gen-merged-schema`.

### Changed

- **The bundle's schema files sit in `.lokf/schema/`**: `lokf.yaml` and the `lokf adapt` copy `ocsf.yaml`, as KTL v0.62.0 lays them out.

## [0.1.0] - 2026-11-05

### Added

- **A LinkML rendering of the Open Cybersecurity Schema Framework (OCSF) 1.9.0**, written by `scripts/ocsf_to_linkml.py` from the tag's files and OCSF's compiled form of them. Every key is OCSF's own, so a real event validates unchanged against the class its `class_uid` names.
- **`tests/ocsf_rules.py`**, which checks what JSON Schema cannot, in the terms of OCSF's own validator: profiles and what they require, `type_uid`, observable names, path constraints, enumerated array labels, data type lengths and `metadata.version`.
- **A test that walks OCSF's compiled schema beside the classes in both directions**, and a counter-example of each list, constant, required attribute, constraint and data type bound.
- **`just test-real-events`**, a job outside the required checks, which compares the verdict on each of the 93 events of ocsf/examples with what OCSF's validator found.
- **A weekly upstream watch** that reports a new OCSF release, a moved tag or a changed file.
- **Mappings to lmodel/cve, lmodel/cwe, lmodel/nist-nvd, lmodel/kev-catalog, lmodel/attack and lmodel/stix**, each held by a test to a released copy. Mappings to the D3FEND terms that OCSF's references name on a class, an object or an attribute, or that D3FEND's own file ties to OCSF's addresses, each held to D3FEND 1.6.0's file.
- **`.lokf/ocsf.yaml`, the schema's `lokf adapt` copy, rooted on `OcsfBaseEvent`.** The knowledge release attaches it as `schema-<tag>-ocsf.yaml`.
- **The repository's Knowledge Trust Ladder (KTL) knowledge bundle and its sidecar automation**, from the KTL v0.61.0 templates with the lokf floor at 0.9.0, and a knowledge website that replaces the mkdocs site.

### Changed

- **The schema pins the OCSF 1.9.0 tag**, where it held a copy of `main` at 1.9.0-dev and named 1.8.0.
- **An enumerated attribute holds OCSF's integer**, such as `activity_id: 1`, in place of a name the converter invented, such as `activity_id: UNKNOWN`, which no real event holds. A class's list is OCSF's compiled one, and `class_uid` and `category_uid` are constants.
- **A profile's attributes are optional to the JSON Schema**, since OCSF asks for them only of an event that lists the profile. `cloud` and `osint` were required on every event.
- **The classes take the `Ocsf` prefix**, data types the `ocsf_` prefix, and the modules are `ocsf_core`, `ocsf_objects` and an `ocsf_events_*` per category.
- **The template moves to linkml-project-copier v0.5.0**, linkml and linkml-runtime are locked at 1.12.1, and the Python project is named `ocsf-linkml`. PyPI publishing stays off.

### Removed

- **The ten hand-kept SSSOM files**, with their invented confidences and creator, and the prefixes behind them, among them the deleted lmodel/vulnerability-core.
- **The four scripts under `tools/` that worked around LinkML**: linkml 1.12.1 and the integer lists need none of them.
- **The mkdocs site**, which the knowledge website replaces.
