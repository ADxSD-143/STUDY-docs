# Lesson 04 — Repositories and Cloning

## 1. What is a repository?

A Git repository is a project whose files and change history are tracked by Git.

A repository can exist:
- Locally on your computer.
- Remotely on GitHub.
- In both places, connected through a remote.

## 2. Create a local project

Move to the location where you want the project:

```bash
mkdir git-practice
cd git-practice
```

Create a sample file:

```bash
echo "# My Git Practice" > README.md
```

## 3. Initialize Git in an existing folder

```bash
git init
```

This creates a hidden `.git` directory containing repository metadata and history.

Check the status:

```bash
git status
```

The folder is now a local Git repository. It is not automatically uploaded to GitHub.

## 4. What is cloning?

Cloning downloads a repository from a remote location and creates a local working copy, including its Git history and remote configuration.

General syntax:

```bash
git clone REPOSITORY_URL
```

Example:

```bash
git clone https://github.com/firstcontributions/first-contributions.git
```

Then enter the new folder:

```bash
cd first-contributions
```

## 5. Clone into a specific folder name

```bash
git clone REPOSITORY_URL my-local-folder
```

Git creates the local folder using the name you supplied.

## 6. Inspect the cloned repository

```bash
git status
git remote -v
git branch
git log --oneline -5
```

What these commands show:
- `git status`: Current working-tree and staging state.
- `git remote -v`: Configured remote names and URLs.
- `git branch`: Local branches.
- `git log --oneline -5`: Five recent commits in compact form.

## 7. Clone vs fork

| Clone | Fork |
|---|---|
| Creates a local copy on your computer | Creates a GitHub-side copy under your account |
| Done using Git, commonly `git clone` | Done on GitHub using the Fork action |
| Gives you local files and Git history | Gives you a repository you can generally push to |
| Does not create a new GitHub repository under your account | Does not download files to your computer |

Typical open-source workflow:

```text
Original GitHub repository
          |
          | Fork on GitHub
          v
Your GitHub fork
          |
          | git clone
          v
Your local copy
```

## 8. Common mistakes

**Clone URL is incorrect:** Copy the repository URL from GitHub's Code menu.

**Folder already exists and is not empty:** Choose another local folder name or inspect the existing folder before cloning.

**You cloned the original project but cannot push:** Public read access does not mean write access. In open source, fork the repository and push to your fork.

**You ran commands outside the repository:** Use `cd` to enter the project folder, then run `git status`.

## 9. Practice task

1. Create a folder called `git-practice`.
2. Run `git init` inside it.
3. Create a README file.
4. Run `git status`.
5. Clone a public practice repository into a separate folder.
6. Enter the cloned folder and inspect its remote using `git remote -v`.

Next lesson: learn how to stage selected changes and create commits.