# Git recovery and PR review cheat sheet

These are situational commands for the same DeepLense-AI-Scientist workflow. Review paths and status first; do not run all commands blindly.

## Inspect the current PR against upstream

```powershell
git fetch upstream
git log --oneline upstream/main..HEAD
git diff --stat upstream/main...HEAD
git diff upstream/main...HEAD
git diff --check upstream/main...HEAD
```

Triple-dot diff compares your branch with its merge base against upstream main, showing changes attributable to your branch.

## Unstage a file without losing edits

```powershell
git status
git restore --staged path/to/file.py
git diff -- path/to/file.py
```

## Temporarily save unfinished work

```powershell
git stash push -u -m "WIP: current issue"
git stash list
git stash show --stat 'stash@{0}'
```

Return to the original branch before restoring. Use `git stash apply 'stash@{0}'` to retain the backup until you verify the result. The single quotes are useful in PowerShell.

## Update a feature branch when upstream changes

```powershell
git status
git fetch upstream
git log --oneline HEAD..upstream/main
git merge upstream/main
```

Use only if the project or maintainer wants the branch updated. Resolve any conflicts carefully, then rerun tests. If you haven't completed the merge and need to abandon it, use `git merge --abort`. Do not force-push merely to resolve a divergence.

## Undo an intentionally temporary experimental edit

First inspect the exact changes:

```powershell
git diff -- path/to/file.py
```

If **all** unstaged changes in that file are disposable (e.g., a deliberately introduced mutation for a test), then:

```powershell
git restore -- path/to/file.py
```

This discards unstaged edits to the selected tracked file. Do not use it if the file also contains real work you need.

## Locate a change or inspect history

```powershell
git log --oneline -- path/to/file.py
git blame path/to/file.py
git show COMMIT_SHA
git diff COMMIT_A COMMIT_B -- path/to/file.py
```

Replace the placeholder paths and commit IDs with real values.

## Clean up a finished local branch

After verifying the PR is merged and any local work is preserved, switch to main and check merged branches:

```powershell
git checkout main
git pull --ff-only upstream main
git branch --merged
git branch -d branch-name
```

Squash merges may mean Git cannot recognize a branch as merged. If deletion is refused, inspect it and keep it rather than forcing deletion.

**Safety:** Avoid `git reset --hard`, `git clean -fd`, and `git push --force` in the normal workflow. They can destroy local work or overwrite remote history.

[Back to main command reference](README.md)
