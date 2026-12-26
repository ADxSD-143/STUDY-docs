# Issue register

Snapshot: 2026-12-26 IST. Links point to the upstream project.

## Reports I opened

| Issue | Finding | Outcome |
| --- | --- | --- |
| [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722) | Rounded recall can select the wrong weakest supported class. | Closed; implemented in [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778). |
| [#736](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/736) | Saved predictions can contradict probability rows without invalidating a calibration report. | Closed; implemented by [alanasung](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/801) in [PR #801](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/801). |
| [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914) | An unknown saliency condition is silently dropped when another requested name is valid. | Closed; implemented in [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951), merged 26 December. |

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

## Assigned work

| Issue | Type | PR | Status |
| --- | --- | --- | --- |
| [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722) | Correctness bug | [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778) | Merged |
| [#831](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831) | Schema regression tests | [PR #891](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891) | Merged |
| [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914) | CLI / manifest validation | [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951) | Merged |

#831 originated with a maintainer. It requested direct tests for 13 schema constraints plus unknown-field rejection, accepted boundaries and JSON round-trip. The schema and builder were to stay unchanged. [Assignment and acceptance criteria](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831#issuecomment-8025063540).

## Other issues explored or offered to work on

These are public interactions, not claimed implementations. Status is a snapshot; assignment may change later.

| Issue | Area | My interaction | Status / owner |
| --- | --- | --- | --- |
| [#427](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427) | Model II/III simulation noise and flux | Offered to investigate after upstream clarification. [2026-12-17](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/427#issuecomment-7786006115) | open; no assignee listed |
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

See [community discussions](DISCUSSIONS.md) for the design discussion and maintainer feedback. Follow the project's one-assigned-issue-at-a-time policy and avoid overlapping assigned work.
