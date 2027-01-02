# Engineering lessons

## Scientific correctness

- Full-precision values can matter for selection (#722), but existing serialized contracts may deliberately require rounded metrics (#1057). Preserve established contracts and choose a tolerance matching their precision when the decision rule permits it.
- Calibration artifacts must be internally consistent; tied maximum probabilities can admit multiple legitimate saved predictions (#736).
- Validate requested experimental conditions before expensive processing. A successful exit and written files alone do not guarantee that the intended experiment ran (#914).
- Aggregate accuracy can improve while an individual class loses recall. Report secondary class-level evidence while respecting the primary evaluation protocol (#751).

## Testing and review

- Build a minimal synthetic fixture and reproduce the failure before implementing the fix.
- In Pydantic tests, assert structured error location and type when those form the validation contract. Avoid fragile message text unless the message is the intended user-facing behavior.
- Use one invalid field per parameterized test; add descriptive `ids=` for readable failures. Adopted in #951 after review of #891.
- Mutation checks verify a test detects removal of the intended guard. Revert experimental mutations before committing.
- Test positive behavior and edge cases alongside rejection behavior. Include an end-to-end regression where partial or misleading output is a concern.
- Keep code synchronized when tools and scripts duplicate logic; retain explanatory cross-reference comments.

## Local development checklist

Windows / Python 3.12 / uv. Start from a clean, synchronized branch and keep PR scope minimal.

```powershell
git status --short
git switch main
git fetch upstream
git merge --ff-only upstream/main
# Create the issue-specific branch and implement the agreed change.
uv run pytest -q
uv run ruff check .
git diff --check
# Stage only intended files, then check the staged diff.
git diff --cached --check
git diff --cached --stat
```

When review or formatting requires it, run targeted Ruff whitespace rules on changed files (`E302,W291,W292,W293` with `--preview`). Inspect staged diff before committing. The contributor used this extra check after review of #778 and corrected trailing spaces/newline issues in #891/#951.

## Handling unrelated failures

- #778: disclosed Windows CRLF/LF sandbox failures in the initial full run.
- #891: reproduced the Windows path-separator assertion on main, reported it in the PR and left unrelated code unchanged. Maintainer linked #849 and #888.
- #951: full local suite passed after upstream synchronization; report warnings and skips accurately, alongside CI rather than conflating environments.

## Lessons from the 26 December review and design discussion

- A strong regression suite also protects valid behavior: #951's eight cases caught all 11 maintainer mutants while independent randomized and end-to-end checks preserved current outputs for valid selections.
- Validate inputs before expensive I/O and before producing output artifacts; a monkeypatched hashing function can make ordering guarantees directly testable.
- Wrappers can hide backend capabilities when callers inspect signatures. Regression tests should establish optional argument forwarding without changing default behavior.
- Scientific comparisons need a predeclared primary contrast, matched budgets and seeds, explicit cost accounting, and saved evidence that can be regenerated without new training. Separate descriptive metrics from selection criteria.

## Lessons from 27–29 December

- Separate rounding at the metric producer from floating-point subtraction at the decision boundary. Test exact equality in both directions, genuine excess, zero limits, and guard precedence (#1057).
- Bound practical impact before changing a scientific metric contract: mentor independently examined exact-boundary frequency and distance from published results, then chose the narrower fix preserving serialized values.
- Identical aggregate metrics can hide different error sets. Align sample identities, compare all seed pairs and normalize class-specific error overlap against chance; avoid causal claims from descriptive diagnostics (#958 / #783).
- When local tests fail, reproduce on clean upstream, isolate the environment variable, compare launchers, and report a separate issue. #1157 distinguished WSL inline execution from Git Bash and LF file execution; explicit LF also prevented a CRLF activation-fixture failure.
- Report CI and local results separately: #1156 CI passed 5,143 tests despite five reproducible Windows baseline failures locally. Do not alter unrelated production code to make a PR appear green.

## Lessons from the 29–30 December reviews

- A tolerance must catch the intended equality cases without admitting genuine excess. Independent correct-count sweeps and deliberately wrong mutations validate both sides; check previously published decisions for unintended changes (#1156).
- Portable test execution can differ from shell source semantics. Compare launchers using a tiny reproducer, execute actual script files with LF, and test that existing assertions still catch production regressions (#1233).
- Patience counters with a minimum improvement threshold can conceal cumulative gains; evaluate stopping policies on identical saved training trajectories, not separate noisy runs (#1164).
- For a research diagnostic, agree the sample alignment, pair groups, chance baseline and comparison statistic before computing results; exploratory evidence must not select the primary recipe (#783).

## Research protocol lessons — 30 December

- Compare matched seeds against different seeds **within the same cross-set comparison** to reduce confounding by run-set differences; retain within-set pairs as context rather than mixing them into the headline contrast.
- For fixed class size N, expected intersection under independent marginal errors is n1*n2/N. Equal-class excess overlap expressed in percentage points makes the score interpretable across groups; many pairs share checkpoints, so interpret the contrast descriptively.
- Predeclare the statistic and validate exact sample alignment before any computation. Artifact format coordination enables downstream analysis without retraining or changing the primary study. See [#783 protocol](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8224701894) and [artifact confirmation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/783#issuecomment-8227822962).

## Research design lessons — 31 December / 1 January

- Aggregate confusion matrices establish marginal miss rates, not sample-level joint failure. Compare identical image identities under the same condition; validate campaign/checkpoint provenance before estimating overlap.
- Matching on a physical factor can be impossible by quantile thirds when many values tie. Use the verified common-factor subset, preserve exposure blocks and report excluded groups separately; do not infer causality from adjusted association.
- With marginal miss probabilities p and q, feasible joint overlap is between max(0,p+q-1) and min(p,q). Report bounds and choose interpretation precision independently of observed overlap. A marginal paired McNemar test answers a different question than whether misses co-occur.
- Whole-group bootstrap and whole within-architecture seed-vector permutations can preserve dependence; the latter is a proposed null model awaiting approval. See [#1321 feedback](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8263275567).

## January overlap implementation and review

- Reuse artifact validators but enforce experiment-specific identity and class/seed/checkpoint mappings; use independent exact arithmetic to cross-check every pair. Preserve saved tie decisions and reject duplicate inputs.
- Equal aggregate accuracy does not imply common errors; chance adjustment changes ranking (seed-1 no_sub has most shared errors but axion highest excess). Pair dependence and differing marginal rates limit interpretation. [#1388](https://github.com/ML4SCI/DeepLense-AI-Scientist/pull/1388).
- Exclusive creation prevents overwrites but failed writes can leave truncated files. Test retry, disk-full, interruption, close/cleanup failure and existing-file integrity. Disclose concurrent replacement risks instead of silently promising atomicity.
- Analytic permutation SD can replace simulation for the block-weighted null when whole seed vectors are exchangeable within blocks; set the interpretation band on the null width before examining actual overlap. [#1321 mentor explanation](https://github.com/ML4SCI/DeepLense-AI-Scientist/issues/1321#issuecomment-8290828724).

## Collaboration

Check assignment status, avoid duplicate work, communicate concrete evidence, and document follow-up changes. Self-reported issues can be fixed by another contributor; the report itself still has value. Follow the maintainer's one-assigned-issue-at-a-time rule.
