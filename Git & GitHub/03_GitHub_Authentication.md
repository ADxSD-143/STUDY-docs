# Lesson 03 — Connect Git to Your GitHub Account

## 1. Git identity vs GitHub authentication

These are two different things:

- `git config user.name` and `user.email` set the author information written into commits.
- Authentication proves to GitHub that you are allowed to access an account or repository.

Configuring a name and email does **not** log you in to GitHub.

## 2. Recommended beginner method: GitHub CLI over HTTPS

GitHub CLI (`gh`) is an official command-line tool for working with GitHub.

Official installation instructions:

https://cli.github.com/

On Windows, you can install it using the official installer or Windows Package Manager if available:

```powershell
winget install --id GitHub.cli
```

Close and reopen the terminal, then verify:

```bash
gh --version
```

## 3. Sign in

Run:

```bash
gh auth login
```

Choose:
1. GitHub.com
2. HTTPS
3. Authenticate Git with your GitHub credentials when asked
4. Login with a web browser
5. Copy the one-time code shown in the terminal
6. Press Enter and complete authorization in the browser

Follow the prompts shown by your installed CLI version.

## 4. Verify authentication

```bash
gh auth status
```

This should show the account that is authenticated and the active protocol.

To see the authenticated username:

```bash
gh api user --jq .login
```

## 5. Configure Git to use GitHub CLI credentials

During the HTTPS login flow, GitHub CLI can offer to configure Git authentication. If it did not, run:

```bash
gh auth setup-git
```

This configures Git to use GitHub CLI as a credential helper for supported Git operations.

## 6. Alternative: Git Credential Manager

Git for Windows commonly includes Git Credential Manager. With HTTPS remotes, Git may open a browser sign-in flow when authentication is needed. Complete the official browser prompt and let the credential manager store credentials securely.

Do not paste a password or token into a Git remote URL.

## 7. Alternative: SSH authentication

SSH is another way to authenticate Git operations. It requires generating a key pair, adding the **public** key to GitHub, and keeping the **private** key secure.

Official guide:

https://docs.github.com/en/authentication/connecting-to-github-with-ssh

We will cover SSH setup in a dedicated advanced lesson. Do not upload or share your private key.

## 8. Important security rules

- Never share a Personal Access Token (PAT).
- Never commit tokens, passwords, or private keys.
- Do not store secrets in a public repository.
- Use browser-based authentication or a secure credential manager.
- If a token or private key is exposed, revoke or rotate it immediately.

## 9. Troubleshooting

**`gh: command not found`**
Install GitHub CLI, then restart the terminal.

**Authentication failed**
Run `gh auth status`, then retry `gh auth login`.

**Git asks for credentials repeatedly**
Check that you are using the intended remote URL and run `gh auth setup-git` if using GitHub CLI with HTTPS.

**Permission denied while pushing**
Authentication may be successful but the account may not have write permission. Check whether the remote points to your own fork and whether you have access.

## 10. Practice task

Run these commands and inspect the output:

```bash
gh --version
gh auth login
gh auth status
gh api user --jq .login
```

You should be able to explain why Git identity and GitHub authentication are separate concepts.