# Issue register

Snapshot: 2027-01-02 IST. Links point to the upstream project.

## Reports I opened

| Issue | Finding | Outcome |
| --- | --- | --- |
| [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722) | Rounded recall can select the wrong weakest supported class. | Closed; implemented in [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778). |
| [#736](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/736) | Saved predictions can contradict probability rows without invalidating a calibration report. | Closed; implemented by [alanasung](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/801) in [PR #801](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/801). |
| [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914) | An unknown saliency condition is silently dropped when another requested name is valid. | Closed; implemented in [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951), merged 26 December. |
| [#1057](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057) | Experiment loop misclassifies the inclusive 6% gap boundary due to rounding and floating-point subtraction. | Closed 29 December; [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156) merged. |
| [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157) | Five Slurm test failures when Windows selects the WSL Bash launcher. | Closed 30 December; assigned 29 December and fixed in [PR #1233](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233). |
| [#1321](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321) | Cross-architecture shared substructure detection misses at `mass_095` | Open; design-only, first claim when study opens if free; #783 first. |

### #722 — Weakest-class recall

- Observed 200/201 for CDM and 199/200 for axion. Both display as 0.9950, although axion has lower actual recall.
- Both classes have samples, so the earlier zero-support guard does not resolve this case.
- Proposed unrounded recall for selection, with the rounded reporting, exact ties and absent-class handling unchanged.
- Maintainer reproduced it and identified the matching summary implementation in the reliability script. [Assignment and scope](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722#issuecomment-7938267570).

### #736 — Inconsistent calibration inputs

- A schema-v2 probability artifact with labels `[0, 1]`, predictions `[1, 0]` and probabilities `[[0.9, 0.1], [0.1, 0.9]]` produced a report with accuracy 1.0.
- The validator checked count and index range, while the report derived accuracy from probabilities.
- Proposed rejecting a saved class with probability strictly below the maximum, keeping tied maxima valid and predictions optional.
- Maintainer reproduced the mismatch and assigned the implementation to alanasung because I held #722. [Scope and decision](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/736#issuecomment-7938279299). Report credited separately from implementation.

### #914 — Unknown saliency conditions

- Compared group validation with row filtering in `images_from_manifest()`.
- CPU reproduction with a tiny CNN and synthetic v2 manifest: `nominal,ring_matched` selects six images; `nominal,ring_matchd` succeeded with three and wrote both output artifacts. The report's requested condition metadata and actual per-condition results differed.
- Proposed validating requested names against the entire manifest before hashing, with a sorted error and manifest path.
- Maintainer independently reproduced and accepted the scope, including preserving known conditions with no matching selected rows. [Assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914#issuecomment-8058049541).
- Closed on 26 December after #951 merged; [independent maintainer validation](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951#issuecomment-8083954863) caught all 11 mutants and checked 600 randomized selections.

### #1057 — Experiment loop gap boundary

- Reproduced three scripted cases on 27 December: a genuine gap above 0.06 can be rounded to a false stop; an exact 0.06 gap can be represented slightly above it and cause extra training.
- [Maintainer verification and assignment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057#issuecomment-8137336165), 28 December: independently reproduced all three cases, found approximately 48% of exact-boundary cases with 1,800 samples per split miss the stop, and found no published result close enough to be affected.
- Agreed scope: one predicate allowing `5e-5 + 1e-9`, preserving four-decimal stored metrics and existing collapse/regression checks. Submitted [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156) on 29 December, with seven regression cases.

### #1157 — Windows Slurm test portability

- Discovered during #1057 full-suite testing; reproduced the five failures on clean upstream `31b8abb`. The same cases pass with Git Bash.
- Isolated the discrepancy to inline multiline script execution via the WSL launcher; file execution with explicit LF line endings resolves those five failures and two additional CRLF fixture cases.
- Temporary test-only change: 74/74 Slurm tests passed under the WSL launcher; Linux Bash also passed 74/74 before and after. No production renderer change or cluster failure claimed.
- [Assigned and scope approved 29 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157#issuecomment-8192351827) after #1057 closed. [PR #1233](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233) merged 30 December; all 74 cases passed in all three environments.

### #1321 — Cross-architecture robustness diagnostic

- Opened 31 December based on published #731 Phase 4 counts: holdout axion nominal misses 0/500 for each model, at mass_095 410/500 C4 and 308/500 ResNet. Full-sample chance overlap 50.51%, not actual shared misses or matched-subset baseline.
- Revised to identical-image comparison, host-mass factor/exposure matching, whole-group resampling and provenance checks. [ThatKJ confirmed retained predictions](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8259677669) for seven arms; release with SHA256SUMS proposed, not yet verified.
- [1 January mentor response](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263275567) reproduced counts and verified 85/100 holdout axion groups at full-precision common factor 0.94060664. Primary subset accepted; all 100 sensitivity, remaining 15 physically distinct; estimate interpretation band under independence before observed overlap, show feasible range, mass_0975 descriptive.
- [My follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263582278) proposed within-exposure-block permutations of whole five-seed vectors, retaining seed dependence and marginals, plus block-weighted overlap bounds. Await mentor feedback; study is not assigned, first claim when it opens if free, after #783.

- [2 January follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8290828724): Aatmaj accepted the whole-vector null, gave the exact block-weighted permutation SD formula and interpretation band max(2 pp, 3.2 × SD). [Acknowledged](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8291034483); design remains gated, #783 first.

## Assigned work

| Issue | Type | PR | Status |
| --- | --- | --- | --- |
| [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722) | Correctness bug | [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778) | Merged |
| [#831](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831) | Schema regression tests | [PR #891](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891) | Merged |
| [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914) | CLI / manifest validation | [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951) | Merged |
| [#1057](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057) | Numerical convergence correctness | [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156) | Merged 29 December |
| [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157) | Windows test portability | [PR #1233](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233) | Merged 30 December |

#831 originated with a maintainer. It requested direct tests for 13 schema constraints plus unknown-field rejection, accepted boundaries and JSON round-trip. The schema and builder were to stay unchanged. [Assignment and acceptance criteria](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831#issuecomment-8025063540).

## Other issues explored or offered to work on

These are public interactions, not claimed implementations. Status is a snapshot; assignment may change later.

| Issue | Area | My interaction | Status / owner |
| --- | --- | --- | --- |
| [#427](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427) | Model II/III simulation noise and flux | Offered to investigate after upstream clarification. [2026-12-17](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427#issuecomment-7786006115) | open; WadekarPrashant (documentation-only scope confirmed 1 January) |
| [#457](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/457) | Slurm shell-script safety | Expressed interest in secure validation and regression testing; respected reservation. [2026-12-17](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/457#issuecomment-7785884397) | closed; no assignee listed |
| [#644](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/644) | Dataset shape / empty arrays | Reviewed ed6a937; offered remaining loader validation and tests. [2026-12-20](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/644#issuecomment-7889961998) | closed; shlokgour |
| [#645](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/645) | Centroid training provenance | Suggested reporting one actual epoch while retaining requested epochs. [2026-12-20](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/645#issuecomment-7889742862) | open; Ipshita-2008 |
| [#709](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/709) | Experiment CLI flag checks | Asked to take the issue. [2026-12-21](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/709#issuecomment-7919383573) | closed; SukritiChauhan |
| [#710](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/710) | Corrupt NPY file diagnostics | Asked to take the issue. [2026-12-21](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/710#issuecomment-7919378140) | closed; Ayushagrawal-cse |
| [#719](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/719) | Annulus validation | Offered a split of finite-centre regression work, subject to approval. [2026-12-21](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/719#issuecomment-7920243223) | closed; Sukhesh-Garg07 |
| [#743](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/743) | Output path validation | Expressed interest. [2026-12-22](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/743#issuecomment-7938338332) | closed; Arnav0027 |
| [#827](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/827) | Shadow planner guards | Expressed interest. [2026-12-23](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/827#issuecomment-7999583934) | closed; Light172006 |
| [#829](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/829) | Dataset integrity regression coverage | Requested assignment. [2026-12-23](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/829#issuecomment-7999735013) | closed; rohitrksingh1920 |
| [#830](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/830) | Local model port validation | Suggested central wrapper validation and rejecting booleans explicitly. [2026-12-23](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/830#issuecomment-7999739530) | closed; SukritiChauhan |
| [#904](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/904) | Architecture/training config regression tests | Requested assignment with prior #831 experience and descriptive test IDs. [2026-12-25](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/904#issuecomment-8044019772) | closed; varun-aahil |
| [#1018](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1018) | Recovery-arm validation | [Requested assignment 27 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1018#issuecomment-8101763032) | Assigned to JivheshDharankar; closed |
| [#1020](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1020) | Home path expansion | [Requested assignment 27 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1020#issuecomment-8101754482) | Assigned to rohitrksingh1920; closed |
| [#1022](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1022) | Docker sandbox failure tests | [Requested assignment 27 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1022#issuecomment-8101742554) | Assigned to rupamkgp; closed |
| [#1164](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164) | Underfitting / convergence research design | [Patience-boundary observation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8190515110) accepted into protocol | Open; measurement first, no assignment to me |
| [#783](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783) | BatchNorm and checkpoint diagnostics | [Standalone overlap script confirmed](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8192484580) | Open; ThatKJ owns primary study, [my separate analysis protocol posted](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224701894); artifact support confirmed; mentor approved small separate PR; [#1388](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388) submitted 1 January, CI green, awaiting review |
| [#1336](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1336) | Planner CLI regression tests | [Requested assignment 1 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1336#issuecomment-8263226355) | Closed; assigned Gotham-Guardian-dev |
| [#1337](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1337) | Model I CLI help coverage | [Requested assignment 1 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1337#issuecomment-8263241214) | Open; assigned zaenae |
| [#1338](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1338) | Reused Model I checkpoint validation tests | [Requested assignment 1 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1338#issuecomment-8263235679) | Open; assigned rupamkgp |
| [#1403](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1403) | AI scientist and multi-seed settings tests | [Requested 2 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1403#issuecomment-8290878724) | Open; no assignment confirmed |
| [#1404](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1404) | Search/planner CLI help flags | [Requested 2 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1404#issuecomment-8290889840) | Open; no assignment confirmed |
| [#1405](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1405) | Two-stage evaluation regression tests | [Requested 2 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1405#issuecomment-8290885832) | Open; no assignment confirmed |

See [community discussions](DISCUSSIONS.md) for the design discussion and maintainer feedback. Follow the project's one-assigned-issue-at-a-time policy and avoid overlapping assigned work.
