# Lesson 02 — Installation and Configuration

## 1. Install Git on Windows

Download Git for Windows from the official source:

https://git-scm.com/download/win

Run the installer. The default options are suitable for most beginners. During setup, keep Git Bash and Git Credential Manager enabled if offered.

After installation, close and reopen your terminal.

## 2. What is a terminal?

A terminal is a text-based interface where you type commands to interact with your computer.

Common options on Windows:
- **Git Bash:** A Bash-like terminal installed with Git for Windows.
- **PowerShell:** Windows command-line shell.
- **VS Code Terminal:** An integrated terminal inside VS Code. Its shell can be Git Bash or PowerShell.

For this guide, examples use Git Bash unless a command is explicitly labelled otherwise.

## 3. Verify installation

Run:

```bash
git --version
```

Example output:

```text
git version 2.x.x.windows.x
```

The exact version will vary. If the command is not recognised, reopen the terminal. If it still fails, check that Git for Windows installed correctly and is on PATH.

## 4. Configure your Git identity

Git records an author name and email in commits. This is commit metadata; it does not authenticate you to GitHub.

Set your name:

```bash
git config --global user.name "Your Name"
```

Set your email:

```bash
git config --global user.email "YOUR_EMAIL"
```

Use an email associated with your GitHub account, or your GitHub-provided noreply email if you prefer not to expose your personal email in commit metadata.

## 5. Understand the flags

- `git config`: Reads or changes Git configuration.
- `--global`: Applies the setting to your user account for all repositories, unless a repository-specific setting overrides it.
- `user.name`: Commit author name.
- `user.email`: Commit author email.

Configuration scopes:
- `--system`: System-wide settings.
- `--global`: User-level settings.
- `--local`: Current repository settings (the default when inside a repository).

## 6. Verify your identity settings

```bash
git config --global user.name
git config --global user.email
```

Or view all global settings:

```bash
git config --global --list
```

To see where a setting came from:

```bash
git config --show-origin --get user.name
```

## 7. Set the default initial branch name

Many projects use `main` as their default branch:

```bash
git config --global init.defaultBranch main
```

This affects newly initialized repositories. It does not rename branches in existing repositories.

## 8. Useful terminal navigation commands

Git Bash:

| Command | Purpose |
|---|---|
| `pwd` | Show current directory |
| `ls` | List files and folders |
| `cd folder-name` | Enter a folder |
| `cd ..` | Go to parent folder |
| `mkdir project-name` | Create a folder |
| `clear` | Clear terminal screen |

If a path contains spaces, wrap it in quotes:

```bash
cd "/d/open source"
```

## 9. Common mistakes

**Command not found:** Git may not be installed or the terminal may need to be restarted.

**Wrong email on commits:** Update the global email with `git config --global user.email "EMAIL"`. Existing commits are not automatically rewritten.

**Name/email confusion:** These settings identify the commit author. They do not sign you in to GitHub.

## 10. Practice task

1. Install Git.
2. Open Git Bash.
3. Run `git --version`.
4. Configure your name and GitHub-associated email.
5. Verify both settings.
6. Set the default branch to `main`.

Do not put passwords, access tokens, or private keys in Git configuration.