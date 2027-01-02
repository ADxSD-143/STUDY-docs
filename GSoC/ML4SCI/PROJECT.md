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
| Experiment convergence | `src/dlens/agents/_experiment_loop.py`, `src/dlens/tools/_torch_backends.py`, `tests/test_experiment_loop.py` | [#1057](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1057), [PR #1156](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1156) |
| Slurm test portability | `tests/test_slurm.py`; subprocess Bash launcher and shell fixture line endings | [#1157](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1157) |
| Checkpoint diagnostics | Model I validation-probability artifacts; per-class and per-sample error overlap | [PR #958](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958), [#783](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783) exploratory |
| Model I robustness | #731 Phase 4 confusion counts, holdout manifest, host-mass perturbations and per-seed predictions | [#1321](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321) exploratory research design |

## Roadmap notes

The design-first planner proposal #751 aims to expand the planner's ability to change architecture, training schedules and data. The discussed stages cover architecture edits, schedule controls, augmentation/subset policy, simulation/data provider, baselines and diagnostics, and measured comparison. The maintainer stated on 24 December that implementation waits for prerequisite measured runs and that no milestone is assigned yet at that point. Default behavior must remain stable, with new controls opt-in. [Maintainer roadmap discussion](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8025123911).

On 26 December, [the M6 working protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8084266996) was agreed in principle: four arms (default/expanded ReAct, widened random/tree), equal-run primary comparison and matched-cost secondary analysis, paired seeds, explicit decision-axis tags, and new output files with offline resummarization. First comparison excludes data growth. `scripts/compare_planners.py`'s timing wrapper needs optional-argument capability preservation and an offline regression test. #494 and #425 must complete before code opens; M6 follows M1–5. [Potential offline/GPU work split](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8094217858) was [confirmed on 27 December](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8101598350): my forwarding test belongs in the first M6 PR, while measured-run staffing remains open. The [28 December update](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/751#issuecomment-8158142507) added a predeclared secondary matched-prefix test evaluation. Implementation remains gated.

Model I checkpoint diagnostics: [PR #958](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/958#issuecomment-8137353804) connects the proposed sample-level overlap analysis to #783, using paired per-sample probabilities from the [checkpoint release](https://github.com/WadekarPrashant/DeepLense-AI-Scientist/releases/tag/model1-measured-run-checkpoints-v1). This is exploratory, not a completed experiment.

On 29 December [Aatmaj approved a standalone 45-pair overlap script](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8192484580), with tests for image alignment and per-class chance overlap. The [30 December primary protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224298660) identifies ThatKJ as owner of the BatchNorm study; my separate diagnostic is a small PR after protocol confirmation. #958 supplies the frozen ORIG baseline.

On 30 December the [separate analysis protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224701894) specified all 45 ORIG pairs, class-equal excess overlap and the matched-seed minus different-seed cross-set contrast. The [artifact confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8227822962) ties the diagnostic to schema-v2 RE-BN-primary prediction outputs, to be released with the run. This enables before/after error recovery analysis without changing model weights or recipe selection. Standalone implementation and offline tests remain pending.

The convergence design discussion [#1164](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1164) distinguishes numerical correctness (#1057, resolved) from a scientific choice of stopping policy. The proposed patience-restoration counts were accepted; evidence comes from predeclared offline replay of rules on shared trajectories before changing defaults.

The 31 December [cross-architecture robustness proposal #1321](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321) extends the shared-error diagnostic to transformed host-mass images from Phase 4. The mentor verified the common-factor subset on 1 January, accepted its use for primary comparison, and kept the study design-only until its turn opens. #783 implementation was explicitly approved first; ThatKJ's [primary BatchNorm study PR #1351](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1351) is separate from my overlap script. #494 measured results merged (#1242), but features/studies still open sequentially.

On 1 January, [PR #1388](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388) implemented the separate offline ORIG checkpoint overlap diagnostic in `scripts/analyze_error_overlap.py` and `tests/test_error_overlap.py`, reporting +3.3213 pp for the predeclared matched-seed contrast. Pending review; #1351's recalibrated predictions support a future before/after diagnostic, not a completed follow-up. On 2 January [mentor supplied the analytical null-width formula for #1321](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8290828724), while keeping that study design-only.

Useful reading for continuing research:

- [Experiment planner documentation](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/EXPERIMENT_PLANNER.md)
- [Experiment trajectory](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/experiment_loop_trajectory.json)
- [Agent reliability](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/AGENT_RELIABILITY.md)
- [Architecture search results](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/ARCHITECTURE_SEARCH_RESULTS.md)
- [Budget fairness](https://github.com/ML4SCI/DeepLense-AI-Scientist/blob/main/docs/BUDGET_FAIRNESS.md)

GSoC 2027 organization participation and proposal requirements should be confirmed through the official program when published. This contribution record does not assume selection or claim a roadmap assignment.
