# CampusCare Assignment – Written Answers (Q41–Q46)

---

## Q41. Explain the difference between Working Directory, Staging Area, Local Repository, and Remote Repository.

| Area | Description |
|---|---|
| **Working Directory** | The folder on your computer where you edit files. Changes here are "untracked" or "modified" — Git sees them but hasn't recorded them yet. |
| **Staging Area (Index)** | A preparation zone. When you run `git add <file>`, the file is moved here. It holds a snapshot of what will go into the next commit. You can selectively stage only the files you want. |
| **Local Repository** | The hidden `.git` folder in your project. When you run `git commit`, Git saves a permanent snapshot from the staging area into this local database. It exists only on your machine. |
| **Remote Repository** | A copy of the repository hosted online (e.g., GitHub). When you run `git push`, your local commits are uploaded there. Other team members can `git pull` from it to get updates. |

**Flow:** Working Directory → `git add` → Staging Area → `git commit` → Local Repo → `git push` → Remote Repo

---

## Q42. Why is 'git revert' safer than 'git reset --hard' on a shared branch?

- **`git revert <hash>`** creates a **new commit** that undoes the changes of the target commit. The original bad commit still exists in history. This is safe for shared/public branches because other team members who have already pulled the bad commit won't have their history broken.

- **`git reset --hard <hash>`** **rewrites history** by moving the branch pointer backwards and deleting commits after it. If teammates have already pulled those deleted commits, their local history will diverge from the remote, causing conflicts and confusion. A forced push (`git push --force`) would be needed, which is destructive on shared branches.

**Rule:** On any branch others are working on, always use `git revert`. Reserve `git reset --hard` for local, private branches only.

---

## Q43. What is the difference between 'git stash apply' and 'git stash pop'?

| Command | What It Does |
|---|---|
| `git stash apply` | Restores the stashed changes back into your working directory **but keeps the stash entry** in the stash list. You can apply the same stash again later. |
| `git stash pop` | Restores the stashed changes **and removes (deletes) the stash entry** from the stash list. It's a one-step apply + drop. |

**When to use which:**
- Use `apply` if you want to reuse the same stash on multiple branches.
- Use `pop` (more common) when you're done with the stash and want to clean up.

---

## Q44. What does rebase do, and why might you need 'push --force-with-lease' after rebase?

**What rebase does:**  
`git rebase origin/main` takes all commits on your current branch that aren't on `main`, temporarily removes them, fast-forwards your branch to the latest `main`, and then re-applies your commits one by one on top. The result is a **linear, clean history** — as if you had started your feature branch from the latest version of main.

**Why `--force-with-lease` is needed:**  
Rebase rewrites commit hashes (each re-applied commit gets a new SHA). This means the rebased branch has a different history than what's on the remote. A normal `git push` will be rejected. You need `--force-with-lease` to override this.

`--force-with-lease` is safer than `--force` because it checks that nobody else has pushed to the remote branch since your last fetch. If someone has, it will refuse — preventing accidental overwrites of others' work.

---

## Q45. When should you use merge instead of rebase?

| Use **Merge** when... | Use **Rebase** when... |
|---|---|
| Working on a **shared/public branch** (e.g., `main`) — merge preserves history safely | Working on a **private feature branch** that only you use |
| You want to **preserve the full history** of how branches developed | You want a **clean, linear history** without merge commits |
| You are merging a completed feature into `main` (e.g., via Pull Request) | You want to update your feature branch with the latest `main` before merging |
| Collaborating with others and rewriting history would cause conflicts | Preparing commits before a code review |

**General rule:** Rebase locally, merge publicly.

---

## Q46. Commands to: (a) create a branch, (b) switch branch, (c) push branch to origin

```bash
# (a) Create a new branch
git branch feature-ticket-status

# (b) Switch to the branch
git checkout feature-ticket-status

# OR do both (a) and (b) in one command:
git checkout -b feature-ticket-status

# (c) Push the branch to the remote origin
git push -u origin feature-ticket-status
# The -u flag sets the upstream, so future 'git push' works without specifying origin/branch
```
