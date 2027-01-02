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

### M6 protocol follow-up (25–26 December)

- **25 December:** [Second design comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8071459724): reviewed existing timing accounting and noted that `TimedTraining.train()` exposes only dataset, architecture and config. Signature-based backend capability checks could silently lose `deadline` or future `holdout_base` forwarding. Proposed offline coverage, equal-run primary comparison, matched-cost secondary evidence, separate simulation time and paired class-level metrics.
- **26 December:** [Maintainer's nine-point working protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8084266996): default ReAct, expanded ReAct, widened random and widened tree; equal runs with matched-prefix rule, matched cost secondary, parameter counts per run; primary paired test-accuracy contrast expanded vs default ReAct; five fixed paired seeds if feasible; tag decision axes; optional-argument forwarding regression belongs in first M6 PR; no data growth in first comparison; paired descriptive class evidence and new output files with resummarization. Aatmaj explicitly acknowledged the wrapper finding and noted my offer to help.
- **26 December:** [My reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8086681761) offered timing-wrapper regression tests and offline comparison validation after prerequisites.
- **26 December:** [Inkesk-Dozing's reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8094217858) confirmed five paired seeds (0–4) fit their compute budget and proposed that I cover forwarding/offline validation while they run measured GPU/API experiments and generate reports. Final ownership was subsequently clarified on 27 December.
- **Dependencies:** #494 measured run, #425 cluster run, M1–5. No M6 implementation yet; argument-forwarding ownership acknowledged, pending the milestone opening.

### M6 updates (27–28 December)

- [27 December collaboration confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8100456193): accepted the offline forwarding/testing split and offered backend compatibility and reproducibility checks.
- [27 December maintainer confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8101598350): the forwarding test is mine and belongs in the first M6 PR; five paired seeds 0–4 and expanded vs default ReAct remain fixed.
- [28 December secondary matched-prefix protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8158142507): validation-selected checkpoint from the shorter paired prefix evaluated on held-out test data, predeclared and secondary; Aatmaj reaffirmed my `TimedTraining` forwarding responsibility. Wait for M1–5, #494, #425.

## Sample-level checkpoint error overlap — PR #958 / #783

- [27 December original question](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8125210267): proposed comparing misclassified validation images across independently trained seed-1 checkpoints, particularly `no_sub`, against other seed pairs.
- [28 December maintainer response](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8137353804): the two checkpoints correctly classify 2,335 and 2,342 of 3,600 images; aggregate counts do not show error overlap. Compare every within-set and cross-set seed pair, per class, against chance overlap. Suggested #783 as the exploratory home, coordinated with ThatKJ; prerequisites still apply.
- [28 December acknowledgment](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8143858966): thanked Aatmaj and agreed to develop the idea before sharing it in #783.
- [28 December artifact release](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8148522091): WadekarPrashant shared ten validation probability files and checksums via the [checkpoint release](https://github.com/WadekarPrashant/DeepLense-AI-Scientist/releases/tag/model1-measured-run-checkpoints-v1).
- [29 December follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8162095753): thanked the contributor and offered to examine artifacts and bring the methodology to #783. No completed analysis or assignment claimed.

### Scope agreed for #783 (29–30 December)

- [My coordination question, 29 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8184721845): suggested a reusable standalone overlap script.
- [Aatmaj's scope](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8192484580): use 45 pairs (20 within-set, 20 cross-set different-seed, 5 matched-seed), per-class chance intersection, identical ordered image checks and predeclared comparison statistic; separate small PR using Refs #783 after #1157; report alongside primary results without choosing a recipe.
- [30 December protocol confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224111643) and [ThatKJ's final protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224298660): #731 complete; ThatKJ owns primary BatchNorm study, overlap remains separate and contributes to the same results page. No completed overlap analysis or code claimed.

- [My pre-analysis protocol, 30 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224701894): declared the 45-pair groups, equal-class mean excess overlap in percentage points, and matched-seed minus different-seed cross-set contrast before computing it. Check unique ordered image identities, labels and class ordering; treat shared-checkpoint dependence descriptively; proposed offline tests and requested matching RE-BN-primary predictions.
- [ThatKJ's response, 30 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8227822962): agreed and confirmed wiring schema-v2 predictions for each recalibrated seed, to share alongside the run. No recalibrated files or results claimed published yet.

- [31 December acknowledgment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8249458460): confirmed focus on ORIG baseline first.
- [1 January approval](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8263273087): Aatmaj explicitly approved the 45-pair protocol and small separate PR with Refs #783. For ThatKJ's primary study, replay must retain momentum 0.1 and saved averages, in original batch order, while RE-BN-primary uses reset and cumulative averaging.
- [My reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8263661346): report each of the five matched-seed pair scores alongside the mean, then add per-checkpoint recovery/regression when recalibrated predictions become available. Primary study PR [#1351](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1351) belongs to ThatKJ, not me.

- [1 January PR #1388](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388): ORIG diagnostic implemented and result published with +3.3213 pp predeclared contrast; [replied on #1351](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1351#issuecomment-8284017420) about recovery of 1,016 seed-1 shared errors.

## Cross-architecture detection-failure overlap — #1321

- [Research issue opened 31 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321): same-image cross-architecture errors under host-mass reduction, common factor/exposure strata and conditional whole-group bootstrap; feasibility and reproducibility before analysis.
- [maitray-agrawal's interest](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8249648644), [my coordination reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8250147879), and [their feedback](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8250349079): matching, dependence, missing inputs and overlap interpretation.
- [ThatKJ confirmed retained per-seed predictions](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8259677669) on 31 December and offered checksummed release.
- [1 January maintainer response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263275567): independently verified table, accepted common-factor subset, explained physical differences in the remaining 15, requested data-driven interpretation band and achievable overlap bounds. McNemar compares marginal miss rates rather than joint errors. Design-only, nobody assigned; first claim when opened if free, #783 first.
- [My response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263582278): accepted subset and sensitivity, proposed whole-five-seed vector permutation within exposure blocks to estimate null width before inspecting overlap, requested feedback. This is a proposal, not an accepted final null model.

- [2 January mentor response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8290828724): approved whole-vector permutation logic, derived exact SD and recommended band max(2 pp, 3.2 × SD), omit inside-band conclusion if too wide. [My reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8291034483) accepted formula and confirmed #1388 submitted first.

## Underfitting and stopping-rule design — #1164

- [My observation, 29 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8190515110): 0.700 → 0.703 → 0.706 illustrates cumulative improvement crossing min_val_delta only in the later round. Count hypothetical one-round stops and how many later reset patience.
- [Aatmaj verified and accepted the counts](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8192486994); [reporter agreed](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8193518910), and [my follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8194166111) stressed measurement before conclusions.
- [30 December update](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8224342476): use one long run per seed with small-gap stop disabled, retain checkpoints and replay stopping policies offline; new measured-run evidence from #494 / #1242. The counts remain in scope; no implementation assignment or default behavior change.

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
| 2026-12-26 | [#951 merge review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951#issuecomment-8083954863) | All 11 mutants caught; praised early-validation and known-condition/no-match tests. 600 randomized cases and end-to-end checks preserve valid behavior. |
| 2026-12-28 | [#1057 assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057#issuecomment-8137336165) | Independently reproduced all three numerical cases; scoped a minimal tolerance-only fix preserving serialized metrics. |
| 2026-12-28 | [#1057 acknowledgment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057#issuecomment-8139419895) | Accepted scope and downstream compatibility rationale. |
| 2026-12-29 | [#1156 merge review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156#issuecomment-8192084562) | Numerical boundary and saved-result stability verified; mutations caught. |
| 2026-12-29 | [#1157 assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157#issuecomment-8192351827) | Independent launcher stand-in reproduced failure; test-only fix approved. |
| 2026-12-30 | [#1233 merge review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233#issuecomment-8224016799) | Three-environment testing praised; all 74 passed under normal Bash and stand-in. |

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
| 2026-12-25 | [#751 second design comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8071459724) | Proposed timing-wrapper forwarding, budget accounting and paired descriptive evidence. |
| 2026-12-26 | [#951 thank-you](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951#issuecomment-8086559723) | Thanked mentor for independent validation and merge. |
| 2026-12-26 | [#751 protocol reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8086681761) | Offered offline tests and forwarding validation when prerequisites are ready. |
| 2026-12-27 | [#751 collaboration](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8100456193) | Confirmed proposed offline/GPU split. |
| 2026-12-27 | [#1022](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1022#issuecomment-8101742554), [#1020](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1020#issuecomment-8101754482), [#1018](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1018#issuecomment-8101763032) | Requested assignment; other contributors selected. |
| 2026-12-27 | [#1057 reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057#issuecomment-8126065724) | Confirmed desire to implement my report; waited for assignment. |
| 2026-12-27 | [#958 question](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8125210267) | Proposed sample-level error overlap. |
| 2026-12-28 | [#1057 acknowledgment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057#issuecomment-8139419895) | Accepted mentor's narrowed scope. |
| 2026-12-28 | [#958 follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8143858966) | Acknowledged chance-overlap suggestion. |
| 2026-12-29 | [#958 artifact follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8162095753) | Thanked contributor for prediction files. |
| 2026-12-29 | [#783 coordination](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8184721845) | Proposed standalone analysis script. |
| 2026-12-29 | [#1164 observation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8190515110) | Proposed measuring premature stops and later patience resets. |
| 2026-12-29 | [#1157 reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157#issuecomment-8192824162) | Accepted scope and planned three-environment tests. |
| 2026-12-29 | [#1164 follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8194166111) | Thanked mentor and reporter; emphasized evidence before changes. |
| 2026-12-30 | [#783 pre-analysis protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224701894) | Declared comparison statistic, alignment checks, and requested recalibrated predictions. |
| 2026-12-31 | [#783 reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8249458460) | ORIG baseline first. |
| 2026-12-31 | [#1321 coordination](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8250147879) | Explained revised design and invited feedback while waiting for assignment. |
| 2027-01-01 | [#1336](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1336#issuecomment-8263226355), [#1337](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1337#issuecomment-8263241214), [#1338](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1338#issuecomment-8263235679) | Requested assignment; not confirmed. |
| 2027-01-01 | [#1321 response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263582278) | Accepted mentor refinements and proposed null-width permutation. |
| 2027-01-01 | [#783 approval response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8263661346) | Confirmed individual matched-pair scores and separate PR. |
| 2027-01-01 | [#427 response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427#issuecomment-8263661953) | Acknowledged docs-only resolution and assignment to WadekarPrashant. |
| 2027-01-01 | [#1351 discussion](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1351#issuecomment-8284017420) | Proposed checking recovery of seed-1 shared errors after recalibration. |
| 2027-01-02 | [#1388 review reply](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388#issuecomment-8289289524) | Reproduced partial-write issue and proposed regression tests. |
| 2027-01-02 | [#1388 mentor question](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388#issuecomment-8290282181) | Disclosed concurrent replacement edge case; asked for scope guidance. |
| 2027-01-02 | [#1321 acknowledgment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8291034483) | Accepted analytical null-width formula; waiting for study to open. |
| 2027-01-02 | [#1403](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1403#issuecomment-8290878724), [#1404](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1404#issuecomment-8290889840), [#1405](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1405#issuecomment-8290885832) | Requested assignment; none confirmed. |

## Communication practices

- Read the issue and relevant code before suggesting a solution.
- Provide a minimal reproduction or concrete example when reporting a bug.
- Respect existing assignments and the one-issue-at-a-time workflow.
- When responding to a review, identify what changed and which checks were rerun.
- Keep design discussion collaborative; do not start roadmap implementation before the scope opens.
