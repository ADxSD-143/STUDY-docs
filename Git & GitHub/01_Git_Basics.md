# Lesson 01 — Git Basics

## 1. What is version control?

Imagine writing a project report. You save it as:
- report_final.docx
- report_final_v2.docx
- report_final_latest.docx
- report_final_really_latest.docx

This becomes difficult to manage. Version control solves this problem by recording changes over time.

A **Version Control System (VCS)** helps you:
- Track what changed.
- See who made a change and when.
- Restore an earlier version.
- Work on separate features without disturbing the main project.
- Collaborate with other developers.

## 2. What is Git?

**Git is a distributed version control system.**

It tracks changes in files inside a project. Git works locally on your computer; you do not need an internet connection for normal commits and history inspection.

Example: You are building a Python project. Git can record checkpoints such as:
1. Initial project setup.
2. Added login functionality.
3. Fixed a bug.
4. Added database integration.

Each checkpoint is called a **commit**.

## 3. What is GitHub?

**GitHub is an online platform for hosting Git repositories and collaborating on software projects.**

GitHub provides:
- Remote repository hosting.
- Pull Requests (PRs).
- Issues and discussions.
- Code reviews.
- Project collaboration and automation.

Git and GitHub are not the same thing.

| Git | GitHub |
|---|---|
| Version control software | Online collaboration platform |
| Runs locally or on a server | Hosted service |
| Tracks file changes and commits | Hosts repositories and PRs |
| Works without internet for local tasks | Internet is needed for hosted features |

**Analogy:** Git is the tool that tracks the history of your notebook. GitHub is the online place where you store and collaborate on that notebook.

## 4. Important terminology

| Term | Meaning |
|---|---|
| Repository (repo) | Project folder tracked by Git |
| Working directory | Files you are currently editing |
| Staging area | Changes selected for the next commit |
| Commit | A saved checkpoint of staged changes |
| Branch | An independent line of development |
| Merge | Combining changes from branches |
| Remote | A named reference to another repository |
| Clone | Downloading a repository and its history |
| Push | Sending local commits to a remote |
| Pull | Fetching and integrating remote changes |
| Fork | Your GitHub-side copy of another user's repository |
| Pull Request | Proposal to merge changes into another branch/repository |

## 5. How Git works

The basic Git workflow has three main areas:

```text
Working Directory
       |
       | git add
       v
Staging Area
       |
       | git commit
       v
Local Repository
       |
       | git push
       v
Remote Repository (for example, GitHub)
```

- **Working Directory:** You create or edit files here.
- **Staging Area:** You select which changes should be included in the next commit.
- **Local Repository:** Git stores commits and project history here.
- **Remote Repository:** A hosted copy, often on GitHub.

## 6. What is a Git repository?

A repository is a project whose history is managed by Git.

To turn an existing folder into a Git repository, you will later use:

```bash
git init
```

To download an existing repository, you will use:

```bash
git clone REPOSITORY_URL
```

We will practise both in later lessons.

## 7. First mental model

Remember these four distinctions:

- Git tracks changes; GitHub hosts and enables collaboration.
- A commit is local until you push it.
- A branch lets you work separately.
- A Pull Request asks for a change to be reviewed and merged; it does not automatically merge it.

## 8. Check your understanding

Try answering without looking above:

1. Can Git work without GitHub?
2. Is GitHub itself the same thing as Git?
3. What is a commit?
4. What is the difference between a fork and a clone?
5. Which stage receives changes after `git add`?

**Practice:** Explain the difference between Git and GitHub in your own words before moving to Lesson 02.