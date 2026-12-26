# Project context — DeepLense-AI-Scientist

[Repository](https://github.com/ML4SCI/DeepLense-AI-Scientist) · [Contributing guide](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/CONTRIBUTING.md) · [Roadmap #421](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/421)

The project combines AI-assisted scientific workflows with strong gravitational lensing and dark-matter research. Contributions so far focus on reliable experiment evidence, reproducible run records and input validation. This is a scoped technical map based on the files and discussions encountered during contribution work.

| Area | Relevant files / notes | Contribution evidence |
| --- | --- | --- |
| Analysis | `src/dlens/tools/_analysis.py`; per-class metrics and weakest-recall summary | [#722](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/722), [PR #778](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/778) |
| Calibration | `src/dlens/tools/_calibration.py`, `scripts/run_calibration.py`; probability inputs and metrics | [#736](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/736) |
| Reproducibility | `src/dlens/schemas/_run_manifest.py`, `src/dlens/tools/_run_manifest.py` | [#831](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/831), [PR #891](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/891) |
| Saliency | `scripts/run_saliency.py`, `tests/test_saliency.py`; manifest selection, attribution outputs | [#914](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/914), [PR #951](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/951) |
| Planner evaluation | `src/dlens/agents/_experiment_loop.py`, `docs/experiment_loop_trajectory.json`, `docs/EXPERIMENT_PLANNER.md` | [#751](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751) design input |

## Roadmap notes

The design-first planner proposal #751 aims to expand the planner's ability to change architecture, training schedules and data. The discussed stages cover architecture edits, schedule controls, augmentation/subset policy, simulation/data provider, baselines and diagnostics, and measured comparison. The maintainer stated on 24 December that implementation waits for prerequisite measured runs and that no milestone is assigned yet at that point. Default behavior must remain stable, with new controls opt-in. [Maintainer roadmap discussion](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8025123911).

On 26 December, [the M6 working protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8084266996) was agreed in principle: four arms (default/expanded ReAct, widened random/tree), equal-run primary comparison and matched-cost secondary analysis, paired seeds, explicit decision-axis tags, and new output files with offline resummarization. First comparison excludes data growth. `scripts/compare_planners.py`'s timing wrapper needs optional-argument capability preservation and an offline regression test. #494 and #425 must complete before code opens; M6 follows M1–5. [Potential offline/GPU work split](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8094217858) is proposed, not formally assigned.

Useful reading for continuing research:

- [Experiment planner documentation](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/EXPERIMENT_PLANNER.md)
- [Experiment trajectory](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/experiment_loop_trajectory.json)
- [Agent reliability](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/AGENT_RELIABILITY.md)
- [Architecture search results](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/ARCHITECTURE_SEARCH_RESULTS.md)
- [Budget fairness](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/BUDGET_FAIRNESS.md)

GSoC 2027 organization participation and proposal requirements should be confirmed through the official program when published. This contribution record does not assume selection or claim a roadmap assignment.
