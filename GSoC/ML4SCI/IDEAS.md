# Ideas and research directions

Keep proposed research separate from committed work. These are notes for further investigation and community alignment, not promised deliverables.

## Discussed and accepted in principle

### Per-class evidence for expanded planner evaluation (#751, milestone 6)

- **Question:** Can aggregate gains conceal deterioration for a particular dark-matter class?
- **Evidence:** An existing trajectory shows accuracy 75.17% → 80.17% while CDM recall falls 62.67% → 56.67%.
- **Proposal:** Report changes in recall, precision and F1 per class across matched seeds on the same validation set. Use existing `analysis_result.per_class` data. Keep primary selection/stopping unchanged.
- **Community alignment:** [Maintainer confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-7999667199).
- **Status:** Design input accepted as a secondary measure; no assignment or implementation. M6 waits for the earlier milestones and measured-run prerequisites.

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
