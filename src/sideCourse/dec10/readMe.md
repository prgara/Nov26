
VCS -Version Control system
It is tool used to track, manage and control changes in the source code.
- see exactly what when and who made the changes
- easy to go back to previous version


Git ---> It is a distributed VCS.
It runs entirely on your computer. No internet needed.
track every change to the code and create a complete history.

Github --- online software to host repos, enable team collaboration.

Areas of Git

Working directory --> the actual files you see and edit on your machine right now
Staging area --> A holding area -- files you have selected to take to next save
Repository ---> the permanent history


15 files -- working directory
5 files -- staging area


Download & install Git

git -v

git init --- initialized a git repo

git status -- it is command which tells exactly what git see right now.

File states
- Untracked -- New file git doesn't know about yet
- Staged -- Added to staging area, ready to commit
- Commited -- Saved permanently in local git history

                            add             commit            push
Local repo (working area)  --> Staging area ---> local Commit ---> Remote repo

commit -- captures a snapshot of moment of code at particular time.

git add fileName --- add file to the staging area
git commit -m "Message" --- commiting the files from the staging area
git log --- the check the git commit history


create a new folder and make some file in it.
Make this folder as git repository
Make some changes in the files 
Check the status using git
Add files to staging area
check the status again
Commit files
Check the status again

