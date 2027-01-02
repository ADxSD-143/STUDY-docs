# Ideas and research directions

Keep proposed research separate from committed work. These are notes for further investigation and community alignment, not promised deliverables.

## Discussed and accepted in principle

### Per-class evidence for expanded planner evaluation (#751, milestone 6)

- **Question:** Can aggregate gains conceal deterioration for a particular dark-matter class?
- **Evidence:** An existing trajectory shows accuracy 75.17% → 80.17% while CDM recall falls 62.67% → 56.67%.
- **Proposal:** Report changes in recall, precision and F1 per class across matched seeds on the same validation set. Use existing `analysis_result.per_class` data. Keep primary selection/stopping unchanged.
- **Community alignment:** [Maintainer confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-7999667199).
- **Status:** Design input accepted as a secondary measure; no assignment or implementation. M6 waits for the earlier milestones and measured-run prerequisites.

### Timing-wrapper capability preservation and budget accounting (M6)

- **Finding:** `TimedTraining.train()` in `scripts/compare_planners.py` exposes only three arguments, potentially masking backend support for optional arguments detected through signatures.
- **Proposal:** Preserve the relevant backend capabilities in the expanded comparison mode. Add offline tests proving supported arguments reach the underlying backend, unsupported arguments are not incorrectly passed, and default comparisons remain unchanged. Exact implementation must follow the eventual M1–5 code.
- **Evaluation:** Equal runs with matched prefixes first, matched cost second; explicitly record included costs, parameter counts and decision axes. Exclude data growth initially; track simulation time separately if it is introduced later.
- **Evidence:** [Design comment](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8071459724) and [maintainer agreement](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8084266996).
- **Status:** Accepted in working design; offline tests proposed for first M6 PR. [Potential collaboration](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8094217858) with Inkesk-Dozing; [Aatmaj reserved the forwarding test for me on 27 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8101598350). Wait for prerequisite runs and M1–5 before implementation.

### Sample-level error overlap in independently trained checkpoints (#958 → #783)

- **Question:** Do similar aggregate accuracies reflect difficulty on the same validation images, or different error sets?
- **Evidence:** Seed-1 checkpoints get 2,335 and 2,342 of 3,600 shared validation samples correct. [Original discussion](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8125210267).
- **Exploratory design:** Align per-sample predictions by stable identifiers and verify labels/manifests; compare all within-set and cross-set seed pairs; report per-class error-set overlap, conditional recovery, and expected overlap under independent errors. For a class of size N with a and b errors, chance expected intersection is a*b/N; departures are descriptive, not causal evidence of BatchNorm effects.
- **Community alignment:** [Aatmaj supported the diagnostic](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8137353804), requested all seed pairs and per-class chance baselines, and suggested #783. [Prediction artifacts are available](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8148522091).
- **Status:** Exploratory; [standalone script scope agreed](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8192484580) on 29 December, with 45 pairs, per-class chance and predeclared statistic. [ThatKJ's final protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224298660) confirms separate PR and shared results page. #1157 is closed; the [pre-analysis protocol was posted 30 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224701894). [ThatKJ confirmed matching prediction export support](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8227822962). [Mentor approved implementation on 1 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8263273087); report all five individual matched-seed scores alongside mean. [PR #1388](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388) submitted 1 January; ORIG baseline results available in the PR, not yet merged.

#### Predeclared statistic and validation (30 December)

- Per class: shared errors O, marginal error counts n1 and n2, expected intersection E = n1*n2/1200. Pair score = mean across three classes of 100*(O-E)/1200 (percentage points).
- Primary descriptive contrast: mean pair score for 5 matched-seed cross-set pairs minus mean for 20 different-seed cross-set pairs. The 20 within-set pairs supply context. Pair dependence rules out treating all 45 as independent replicates.
- Validate exactly 3,600 unique ordered image identities, labels and class order for every pair; add offline arithmetic and malformed-input tests. RE-BN-primary prediction export allows subsequent per-checkpoint corrected/newly introduced error counts. Keep all diagnostics exploratory and outside recipe selection.

**ORIG outcome (1 January):** 8.2447 pp matched vs 4.9233 pp different-seed across-set, +3.3213 pp contrast, seed-1 shared errors 1,016. Future recovery analysis: count previously shared errors both correct after RE-BN, persistent shared errors and new errors; compare excess before/after under exactly aligned artifacts. Not part of the current PR.

### Matched-prefix held-out evaluation (M6, community proposal)

[Accepted secondary view](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8158142507): select checkpoints using validation only within the shorter paired run prefix and evaluate those checkpoints on held-out test data. Predeclare the rule before measured runs; the primary comparison remains final validation-selected models within equal maximum-run budgets. This proposal came from another contributor.

### Cumulative validation improvement versus early stopping (#1164)

- A small gap need not imply adequate learning. Default min_val_delta=0.005 means 0.700 → 0.703 → 0.706 can reset patience only at the second increase; a one-round rule could stop earlier.
- Proposed counts: where a candidate policy would stop and when a following round actually resets patience. [Accepted by Aatmaj](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8192486994).
- [Updated protocol guidance](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164#issuecomment-8224342476): offline replay of stopping rules on shared full trajectories per seed, no new rule changes before measurement and predeclared primary metric. Design discussion only.

### Cross-architecture shared detection misses under host-mass reduction (#1321)

- **Question:** At mass_095, do frozen C4 and ResNet miss the same true substructure images beyond their conditional chance overlap? Detecting the wrong substructure class still counts as detection; predicting no_sub is a miss.
- **Evidence:** Holdout axion misses 82.0% C4 and 61.6% ResNet; chance product 50.51% on the full sample. Aggregate tables cannot establish actual overlap. [Issue](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321).
- **Primary design:** 85 common-factor axion groups (factor 0.94060664), split by exposure; all 100 groups and alternate exposure blocks as sensitivity. Use per-image five-seed miss fractions A and B, difference mean(A*B)-mean(A)*mean(B) within blocks, weighted by group counts. Bootstrap entire groups retaining both architectures and five seeds. No independence claim across 25 seed combinations.
- **1 January feedback:** [Aatmaj accepted the subset](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263275567), verified physically distinct 15 remaining groups, requested attainable bounds and null-band width before examining overlap. [My proposed refinement](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263582278) permutes whole seed vectors within exposure blocks to preserve marginals/dependence; [approved in principle on 2 January](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8290828724), with analytical null SD rather than random permutations. Mass_0975 descriptive; missing/unmatched data explicit.
- **Status:** Design-only. ThatKJ has per-seed holdout predictions locally; checksummed release pending. First claim when study opens if free. #783 first; no implementation or results claimed.

**Null precision update (2 January):** SD = sqrt(sum_b(w_b^2 * Var(A_b) * Var(B_b)/(n_b-1))), with population variance per block and block weight by group count. Convert SD to percentage points, choose max(2 pp, 3.2 × SD) before looking at overlap; if band too wide for meaningful equivalence, omit inside-band interpretation. [Mentor guidance](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8290828724).

## Further investigation candidates

| Direction | Research question | First step / constraint |
| --- | --- | --- |
| Validation consistency | Do related scripts and schema boundaries enforce equivalent input assumptions? | Compare code paths, inspect existing tests and search open/closed issues before proposing changes. |
| Reproducibility and provenance | Can recorded metadata diverge from the actual images, training execution or conditions used? | Reproduce a concrete mismatch with synthetic data; preserve current artifact contracts. |
| Mutation-driven coverage | Which existing guards can be removed without any regression test failing? | Start with a small, unassigned area; mutate in isolation and restore all constraints. |
| Planner evaluation | Do improvements transfer across seeds and individual classes? | Follow #751 and related measured-run work; investigate available committed metrics before requiring new compute. |

## Before proposing another issue

1. Prefer a current-main reproduction and a minimal offline case.
2. Search for existing issues, PRs and ownership.
3. Explain practical or scientific impact and a narrow expected fix.
4. Discuss behavior-changing work with maintainers before implementing; wait for assignment when required.
5. Record the evidence and resulting decision here.

No new issue or experiment is claimed from the investigation candidates above.
