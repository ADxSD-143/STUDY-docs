# Git & GitHub — Command Cheatsheet

A quick reference. Read the relevant lesson to understand when and why to use each command.

## Installation and identity

| Command | Purpose |
|---|---|
| `git --version` | Check installed Git version |
| `git config --global user.name "Name"` | Set commit author name |
| `git config --global user.email "EMAIL"` | Set commit author email |
| `git config --global --list` | View global configuration |
| `git config --show-origin --get user.name` | Show where a setting comes from |
| `git config --global init.defaultBranch main` | Set default branch for new repositories |

## GitHub authentication

| Command | Purpose |
|---|---|
| `gh --version` | Check GitHub CLI |
| `gh auth login` | Sign in to GitHub |
| `gh auth status` | Check authentication status |
| `gh auth setup-git` | Configure Git to use GitHub CLI credentials |
| `gh api user --jq .login` | Print authenticated GitHub username |

## Repository basics

| Command | Purpose |
|---|---|
| `git init` | Initialize a local repository |
| `git clone URL` | Clone a remote repository |
| `git status` | Inspect current state |
| `git remote -v` | List remote names and URLs |
| `git log --oneline` | View compact commit history |
| `git branch` | List local branches |

## Staging and commits

| Command | Purpose |
|---|---|
| `git add FILE` | Stage a specific file |
| `git add .` | Stage changes under the current directory |
| `git diff` | Inspect unstaged changes |
| `git diff --staged` | Inspect staged changes |
| `git commit -m "Message"` | Create a commit |

## Branches

| Command | Purpose |
|---|---|
| `git branch` | List local branches |
| `git switch BRANCH` | Switch branches |
| `git switch -c BRANCH` | Create and switch to a branch |
| `git merge BRANCH` | Merge a branch into the current branch |

## Remote collaboration

| Command | Purpose |
|---|---|
| `git remote add origin URL` | Add a remote named origin |
| `git remote set-url origin URL` | Change origin URL |
| `git fetch origin` | Download remote updates without integrating them |
| `git pull` | Fetch and integrate updates from the configured upstream |
| `git push -u origin BRANCH` | Push branch and set upstream tracking |

## Safety reminders

- Run `git status` before staging, committing, or switching branches.
- Inspect `git diff` before staging and `git diff --staged` before committing.
- A successful local commit is not the same as a successful push.
- Never commit credentials, tokens, or private keys.
- Do not use destructive commands such as `git reset --hard` unless you understand exactly which changes they discard.