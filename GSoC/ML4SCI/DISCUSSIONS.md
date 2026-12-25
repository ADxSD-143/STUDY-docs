# Community discussions and mentor feedback

Public project communication only. Summaries reflect the linked comments; details may evolve in the issue threads.

## Design contribution — [#751](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751) (Milestone 6)

**2026-12-23:** Examined `docs/experiment_loop_trajectory.json` and noticed that aggregate validation accuracy can improve while a class's recall deteriorates.

| Metric | Iteration 0 | Iteration 1 | Change |
| --- | ---: | ---: | ---: |
| Validation accuracy | 75.17% | 80.17% | +5.00 pp |
| CDM recall | 62.67% | 56.67% | -6.00 pp |
| CDM F1 | 62.98% | 65.89% | +2.91 pp |
| CDM precision | 63.3% | 78.7% | +15.4 pp |

Suggested reporting per-class recall changes as secondary descriptive evidence across paired seeds on the same validation set, while retaining the primary metric and stopping rules. [Original comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-7991618156).

**Maintainer response, 2026-12-23:** Aatmaj verified the metrics and noted that CDM predictions misclassified as axion increased from 152 to 218; `analysis_result.per_class` already provides the needed metrics. Agreed this is appropriate for descriptive evidence with no additional code required for collecting those values. Selection and stopping remain on the primary metric. [Response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-7999667199).

**2026-12-24:** Acknowledged the response and said I would continue following the earlier milestones. [Follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8040478688). Milestone 6 is not assigned to me; it depends on milestones 1–5 and needs compute/API access.

## Review and assignment feedback

| Date (IST) | Thread | Lesson / outcome |
| --- | --- | --- |
| 2026-12-22 | [#722 assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722#issuecomment-7938267570) | Reproduced rounding defect, asked for both summary implementations and preserving behavior. One assigned issue at a time. |
| 2026-12-22 | [#736 response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/736#issuecomment-7938279299) | Reproduced contradictory input; allow tied maxima and optional predictions. Assigned another contributor while I worked on #722. |
| 2026-12-23 | [#778 review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778#pullrequestreview-6474084229) | Keep cross-reference between mirrored logic and follow surrounding formatting. |
| 2026-12-23 | [#778 follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778#issuecomment-7982679403) | Reported review changes and rerun tests. |
| 2026-12-23 | [#778 merge](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778#issuecomment-7999450166) | Maintainer confirmed tests, no result changes and clean review follow-up. |
| 2026-12-24 | [#831 assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831#issuecomment-8025063540) | Test existing limits individually; use error location/type and mutation tests. |
| 2026-12-24 | [#891 merge](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891#issuecomment-8042061269) | All mutations caught; use descriptive pytest IDs next time. |
| 2026-12-25 | [#914 assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914#issuecomment-8058049541) | Validate globally before hashing; preserve row filtering and existing output format. Start from latest main because #818 changed adjacent files. |

## Public comment history

Each row links an actual comment by ADxSD-143. Offers do not imply assignment.

| Date (IST) | Thread | Contribution |
| --- | --- | --- |
| 2026-12-17 | [#457 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/457#issuecomment-7785884397) | Expressed interest in Slurm validation and respected reserved work. |
| 2026-12-17 | [#427 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427#issuecomment-7786006115) | Expressed interest in simulation noise/flux investigation and waited for upstream guidance. |
| 2026-12-17 | [#427 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427#issuecomment-7808048556) | Expressed interest in simulation noise/flux investigation and waited for upstream guidance. |
| 2026-12-20 | [#645 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/645#issuecomment-7889742862) | Proposed accurate one-pass epoch reporting and provenance tests. |
| 2026-12-20 | [#644 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/644#issuecomment-7889961998) | Reviewed ed6a937 and offered the outstanding empty-array checks. |
| 2026-12-21 | [#710 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/710#issuecomment-7919378140) | Requested assignment on corrupt NPY diagnostics. |
| 2026-12-21 | [#709 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/709#issuecomment-7919383573) | Requested assignment on CLI flag validation. |
| 2026-12-21 | [#719 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/719#issuecomment-7920243223) | Proposed splitting the annulus validation work, subject to maintainer approval. |
| 2026-12-21 | [#722 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722#issuecomment-7921171671) | Proposed full-precision recall selection and regression cases. |
| 2026-12-22 | [#743 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/743#issuecomment-7938338332) | Requested assignment on output path validation. |
| 2026-12-23 | [#751 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-7991618156) | Suggested paired per-class recall as secondary evidence; later acknowledged maintainer's confirmation. |
| 2026-12-23 | [#827 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/827#issuecomment-7999583934) | Offered help with shadow-planner validation. |
| 2026-12-23 | [#831 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831#issuecomment-7999730988) | Requested assignment on manifest-schema regression tests; later reported completed PR and CI. |
| 2026-12-23 | [#829 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/829#issuecomment-7999735013) | Requested assignment on dataset-integrity tests. |
| 2026-12-23 | [#830 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/830#issuecomment-7999739530) | Proposed shared port validation in model wrappers and explicit boolean rejection. |
| 2026-12-24 | [#831 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831#issuecomment-8034678455) | Requested assignment on manifest-schema regression tests; later reported completed PR and CI. |
| 2026-12-24 | [#751 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8040478688) | Suggested paired per-class recall as secondary evidence; later acknowledged maintainer's confirmation. |
| 2026-12-25 | [#904 comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/904#issuecomment-8044019772) | Offered architecture/training validation tests, referencing schema mutation testing and descriptive parameter IDs. |
| 2026-12-23 | [#778 thank-you](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778#issuecomment-8000934238) | Thanked the maintainer and noted lessons from recall handling. |

## Communication practices

- Read the issue and relevant code before suggesting a solution.
- Provide a minimal reproduction or concrete example when reporting a bug.
- Respect existing assignments and the one-issue-at-a-time workflow.
- When responding to a review, identify what changed and which checks were rerun.
- Keep design discussion collaborative; do not start roadmap implementation before the scope opens.
