# ML4SCI — Open-source journey

**Contributor:** [ADxSD-143](https://github.com/ADxSD-143)  
**Organization:** [ML4SCI](https://github.com/ML4SCI)  
**Project:** [DeepLense-AI-Scientist](https://github.com/ML4SCI/DeepLense-AI-Scientist)  
**Preparation:** GSoC 2027 · **Record updated:** 29 December 2026 (IST)

This portfolio records contributions, technical learning and public collaboration with the project. The objective is to understand scientific software deeply, make reproducible improvements, and develop a proposal aligned with the community's priorities.

## Contribution snapshot

| Metric | Count |
| --- | ---: |
| Issues reported | 5 |
| Reported issues closed | 3 |
| Pull requests opened | 4 |
| Pull requests merged | 3 |
| Pull requests awaiting review | 1 |
| Maintainer-assigned issues worked on | 4 |
| Technical design / research discussions contributed to | 2 |

Three PRs are merged and [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156) for [#1057](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057) is open with CI green. [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157) is a separately reported Windows test-portability issue awaiting assignment. Aatmaj [confirmed my M6 forwarding-test responsibility](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8101598350), pending milestone prerequisites, and [supported the checkpoint-error-overlap diagnostic](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8137353804). [#736](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/736) was implemented by another contributor and is not counted as a personal PR.

## Journal and indexes

| Record | Contents |
| --- | --- |
| [Daily journal](daily/2026-12.md) | Dated activity, milestones, outcomes and evidence |
| [Issue register](ISSUES.md) | Bug reports, assigned work, other topics explored and outcomes |
| [Pull requests](PULL_REQUESTS.md) | Implementation, scope, verification and review history |
| [Community discussions](DISCUSSIONS.md) | Public comments, mentor feedback and design participation |
| [Ideas and research directions](IDEAS.md) | Proposed evaluation ideas, open questions and future work |
| [Engineering lessons](LEARNINGS.md) | Testing, debugging, review and reproducibility practices |
| [Project notes](PROJECT.md) | Technical context, roadmap and relevant documentation |
| [Git commands](git-commands/README.md) | Everyday contribution workflow, review and recovery cheat sheets |

## Main milestones

- First bug report and merged fix: [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722) → [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778) (23 December).
- Second merged PR: [#831](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831) → [PR #891](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891) (24 December).
- Saliency bug discovery, assignment and PR: [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914) → [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951) (opened 25 December, merged 26 December).
- Evidence-based design input for planner evaluation: [#751](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751), milestone 6. On 26 December the maintainer [accepted the timing-wrapper test](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8084266996) and a fellow contributor [proposed splitting offline validation and GPU runs](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8094217858). On 27 December Aatmaj explicitly reserved my forwarding test for the first M6 PR; implementation is still gated.

- Fourth assigned contribution: [#1057](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057) → [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156), reported 27 December, assigned 28 December, submitted 29 December; CI passed.
- Research diagnostic: [#958](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8137353804) → #783, sample-level error overlap across independently trained checkpoints; exploratory, not assigned.
- Follow-up portability report: [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157), opened 29 December; awaiting assignment.

## Maintenance

Use IST dates (YYYY-MM-DD) for entries. Append actual activities to the monthly journal and update the relevant index when an issue, PR, or discussion changes. Keep public links, local and CI results separate, and distinguish proposed ideas from accepted or implemented work. Record only known activity; dates without evidence are not filled artificially. This is a living contributor record, not an official GSoC application or selection claim.

[Back to GSoC preparation](../README.md)
