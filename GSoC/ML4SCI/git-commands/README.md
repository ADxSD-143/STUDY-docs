# Git commands — DeepLense-AI-Scientist

A quick-reference for my ML4SCI contribution workflow (Windows PowerShell + GitHub). Run these commands from the root of the **DeepLense-AI-Scientist** clone, not from STUDY-docs.

- `origin`: my fork, `ADxSD-143/DeepLense-AI-Scientist`
- `upstream`: the original repository, `ML4SCI/DeepLense-AI-Scientist`

[Recovery and review commands](RECOVERY.md) · [ML4SCI journal](../README.md)

## 1. First-time setup

```powershell
git --version
git clone https://github.com/ADxSD-143/DeepLense-AI-Scientist.git
cd DeepLense-AI-Scientist
git remote add upstream https://github.com/ML4SCI/DeepLense-AI-Scientist.git
git remote -v
code .
```

Only add `upstream` once. If it already exists, use `git remote -v` to check it.

## 2. Before starting a newly assigned issue

```powershell
git status
git checkout main
git pull --ff-only upstream main
git log -1 --oneline
git checkout -b fix/1057-experiment-loop-gap
```

The branch name above is an example; use the issue number and a short description for each new issue. If the branch already exists, use `git checkout branch-name` instead. If the working tree is dirty or the pull reports divergence, stop and inspect it before switching or syncing.

Our branch naming convention:
- `fix/722-weakest-class-recall` — bug fix
- `test/831-manifest-validation` — regression tests
- `fix/914-saliency-condition-validation` — bug fix

## 3. Commands used while working

| Command | Purpose |
| --- | --- |
| `git status` | Current branch, staged, unstaged and untracked files |
| `git status --short` | Compact summary of changed files |
| `git branch` | List local branches; current branch is marked with an asterisk |
| `git branch --show-current` | Print current branch name |
| `git diff` | Review unstaged changes |
| `git diff --stat` | Summary of modified tracked files |
| `git diff -- path/to/file.py` | Inspect changes in one file |
| `git diff --check` | Check unstaged diff for whitespace errors |
| `git log -5 --oneline` | Last five commits |
| `git show HEAD` | Inspect the latest commit |
| `git fetch upstream` | Fetch upstream updates without merging |

## 4. Before committing

Run the relevant tests and lint separately (these are project commands, not Git commands):

```powershell
uv run pytest tests/test_experiment_loop.py -q
uv run ruff check .
```

Use the test module relevant to the assigned issue. Run the full suite when appropriate.

```powershell
git status
git diff
git diff --check
git add src/dlens/agents/_experiment_loop.py tests/test_experiment_loop.py
git diff --cached
git diff --cached --check
git status
git commit -m "fix(loop): handle floating-point gap boundary"
```

The files and message above are examples for #1057. Prefer staging the intended files explicitly rather than blindly using `git add .`. Never stage API keys, .env files, virtual environments, generated data or unrelated work.

## 5. Push and open a PR

```powershell
git push -u origin HEAD
```

On GitHub, open a pull request from the feature branch in the fork to `ML4SCI/DeepLense-AI-Scientist:main`. Include the intended changes, test results and `Fixes #1057` (replace the issue number for other work).

For additional reviewer-requested changes on the same branch:

```powershell
git status
git diff
git add path/to/changed-file.py
git diff --cached --check
git commit -m "fix: address review feedback"
git push
```

GitHub updates the existing PR automatically; do not create a new PR just for review fixes.

## 6. After merge / before the next contribution

```powershell
git status
git checkout main
git pull --ff-only upstream main
git log -5 --oneline
```

Confirm that upstream includes the merged work. Optionally sync the fork's main with `git push origin main` if it is a safe fast-forward; never force-push main.

**Daily habit:** status → sync → branch → implement → test → diff → stage → commit → push → PR.
