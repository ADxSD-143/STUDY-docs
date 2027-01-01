# Pull requests

All five submissions target [upstream main](https://github.com/ML4SCI/DeepLense-AI-Scientist/tree/main) and were merged by 30 December 2026 (IST). No personal PR awaiting review as of 1 January 2027. #783 standalone diagnostic approved; no personal PR submitted yet. Local results below are from the contribution workflow; CI and maintainer checks are independent evidence.

## [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778) — Unrounded recall selection

- **Linked issue:** [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722) · **Opened:** 2026-12-22 · **Merged:** 2026-12-23
- **Branch:** `fix/722-weakest-class-recall` · **Review follow-up commit:** `da742a1`
- **Implementation:** `src/dlens/tools/_analysis.py` tracks full-precision recall for each supported class. `scripts/run_planner_reliability_v2.py` uses the confusion matrix for equivalent selection in `_summary_from_metrics`. Preserve four-decimal display, exact-tie first-class behavior and zero-support exclusion.
- **Tests:** rounding tie regression in both implementations, plus consistency between the script and tool summary; existing exact-tie/zero-support behavior retained.
- **Local:** 129 focused tests passed; Ruff and diff checks passed. Initial full suite: 3,070 passed, 23 skipped, two Windows line-ending failures (as disclosed in PR).
- **CI:** [3,334 passed, 18 skipped, zero failures](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778#issuecomment-7981515113).
- **Review:** Restore explanatory cross-reference, two blank lines before the function, final newline and an optional blank line. Addressed in `da742a1`.
- **Maintainer verification:** 157 related tests passed, full suite and lint passed; regression tests fail without the fix. Previously recorded results and probe states unaffected. [Merge review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778#issuecomment-7999450166).
- **Merge commit:** `877ca8e`.

## [PR #891](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891) — Run manifest validation rules

- **Linked issue:** [#831](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831) · **Opened and merged:** 2026-12-24
- **Branch:** `test/831-manifest-validation` · **Commit:** `a5e55ca`
- **Implementation:** New `tests/test_run_manifest_schema.py` only (109 insertions). A valid fixture and 14 negative parameterized cases assert Pydantic error location/type. Boundary values, optional nulls and JSON round-trip cover valid inputs. No production code changed.
- **Mutation checks:** Temporarily removed minimum CPU count, dataset digest pattern, artifact kind minimum length and extra-field rejection separately. Each corresponding test failed; restored original schema.
- **Local:** 16 new tests, 27 combined manifest tests passed; Ruff and explicit whitespace rules passed. Full suite: 3,760 passed, 24 skipped, 120 subtests passed, 1 unrelated Windows path separator failure, also reproduced on main.
- **CI:** [3,767 passed, 18 skipped, zero failures](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891#issuecomment-8032200410).
- **Maintainer verification:** All 14 individual mutations caught by matching cases; 49 related tests passed. Windows issue tracked as #849 with #888 under review at the time. Tip for future PRs: add descriptive parameter IDs.
- **Review:** [Accepted and merged](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891#issuecomment-8042061269).
- **Merge commit:** `35eedf6`.

## [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951) — Reject unknown manifest conditions

- **Linked issue:** [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914) · **Opened:** 2026-12-25 · **Merged:** 2026-12-26 09:25 IST
- **Branch:** `fix/914-saliency-condition-validation` · **Commit:** `be986fd`
- **Implementation:** Seven lines in `scripts/run_saliency.py` validate names across the full manifest after group validation, before reading/hashing images. Unknown names appear in sorted order with the manifest path. Existing matching, ordering and default behavior preserved.
- **Scope:** Two files, 115 insertions (7 production, 108 tests). New checks target `tests/test_saliency.py`.

| Regression case | Expected outcome |
| --- | --- |
| Valid + misspelled name | ValueError names typo |
| Misspelling alone | Descriptive ValueError |
| Mixed invalid CLI filter | Neither saliency.json nor maps.npz written |
| Nominal-only | Expected filenames |
| Both valid names in reverse order | Original manifest order |
| Omitted filter | All applicable conditions |
| Known name absent from selected group | Existing empty selection or matching subset behavior |
| Multiple unknown names with case mismatch | Sorted names and manifest path; no hashing |

Before the fix, the mixed list and script test failed because no exception was raised; standalone typo failed the expected message check. After the fix those regressions pass. Applied the previous review's descriptive pytest IDs.

| Local verification | Result |
| --- | --- |
| Saliency test suite | 98 passed, 1 skipped |
| Full suite | 4,123 passed, 24 skipped, 120 subtests passed, 11 warnings |
| Ruff / explicit E302, W291, W292, W293 | Passed |
| Staged diff whitespace check | Passed |

**CI:** [4,129 passed, 18 skipped, zero failures](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951#issuecomment-8068440384).  
**Independent maintainer verification:** [review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951#issuecomment-8083954863) — 4 of 8 cases fail on unfixed main, 4 protect existing behavior; 600 randomized group/condition selections (448 preserved, 152 rejected unknowns); four valid script selections preserve JSON except runtime and preserve maps; invalid selection stops before output folder creation. All 11 mutants caught; full suite 4,131 passed, Ruff clean, CI green.

**Merge commit:** [`23cf77b`](https://github.com/ML4SCI/DeepLense-AI-Scientist/commit/23cf77b4df3256ccb13563fb34a4ad412c7a6d54). [Thank-you follow-up](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951#issuecomment-8086559723).

## [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156) — Handle experiment loop gap rounding

- **Linked issue:** [#1057](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057) · **Opened:** 2026-12-29 00:57 IST · **Merged:** 2026-12-29 21:53 IST.
- **Branch:** `fix/1057-gap-tolerance` · **Commit:** [`a98c82d`](https://github.com/ADxSD-143/DeepLense-AI-Scientist/commit/a98c82d283dffc614ce84aec446bbfc0db26b296).
- **Implementation:** Shared inclusive gap predicate in `src/dlens/agents/_experiment_loop.py` with half the last stored decimal (`5e-5`) plus subtraction tolerance (`1e-9`). Stored training metrics, default threshold, messages, collapse and regression vetoes unchanged.
- **Tests:** Seven cases in `tests/test_experiment_loop.py`: equality in both directions, rounded accuracy, one image above threshold, chance-level validation, and two zero-threshold cases.
- **Local:** 217 focused tests passed; Ruff and diff checks passed. Full Windows suite: 5,133 passed, 5 failed, 36 skipped, 3 xfailed, 120 subtests passed. Five failures were independently reproduced on clean upstream with the WSL launcher and tracked in [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157).
- **CI:** [5,143 passed, 0 failed, 34 skipped; lint and install passed](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156#issuecomment-8161863988).
- **Independent maintainer verification:** [Merge review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156#issuecomment-8192084562) — all near-boundary correct-count pairs at n=1,800 stop exactly as intended; no recorded published decision changes; tests catch removing or enlarging tolerance or dropping abs; compatible with #1100. **Merge commit:** [`382a68e`](https://github.com/ML4SCI/DeepLense-AI-Scientist/commit/382a68eb59de28a3f87366a8def5211f1c60ffc6).

## [PR #1233](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233) — Windows WSL Bash Slurm setup tests

- **Linked issue:** [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157) · **Opened:** 2026-12-30 03:19 IST · **Merged:** 2026-12-30 19:58 IST.
- **Branch:** `fix/1157-slurm-windows-bash` · **Commit:** `c602ed5` · **Base:** `8e15fe2`.
- **Implementation:** Test-only change in `tests/test_slurm.py`: execute temporary LF `job.sh` rather than inline `bash -c`, and force LF in activation fixture; preserve assertions and production renderer.
- **Local:** 74/74 Slurm tests passed under WSL Bash, Git Bash and native Linux Bash (separate equivalent Linux checkout). Full suite: 5,463 passed, 36 skipped, 3 xfailed, 120 subtests passed, 11 warnings. Ruff and diff checks passed.
- **CI:** [5,461 passed, zero failed, 41 skipped](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233#issuecomment-8201112488); install and lint passed.
- **Independent maintainer verification:** [Merge review](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1233#issuecomment-8224016799): 74 passed normal Bash and launcher stand-in; five failures on unfixed main; removing each production failure exit caused two or three tests to fail, respectively. Scope and cross-platform verification praised.
- **Merge commit:** [`bc18ab7`](https://github.com/ML4SCI/DeepLense-AI-Scientist/commit/bc18ab7188da04e878d7f25099b8a7c076990c17).
