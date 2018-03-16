# Carboard[Working Title]: LCD Advertisement Projections for Vehicles Project
This is the Native Android Mobile Application prototype for Tekton Tech Group.
All project details to follow.

- application is built using Native Android


---
# Software Prerequisites
The following software needs to be installed on any dev machine:
    
    
### Windows
1. Install Android Studio 3.0.1
2. Install Git
3. Install Git Bash (A unix bash compiled for Windows)

---
# Dev Workflow
1. Clone the project.
	- Go to your default Android Studio project folder (cd AndroidProjectFolder)
	- execute the following command: git clone git@gitlab.com:anjosantos92/carboard.git
	- Open Android Studio
	- Open Carboard Project

2. Pushing to Remote
	- Go to Project Directory (cd AndroidProjectFolder/Carboard)
	- Git add . (Add all changes made)
	- Git commit -m "Comment Here" (Commit All Chages to local Branch)
	- *Merging of branches to master is done here*
	- To push to remote from master branch, execute this line: git push git@gitlab.com:anjosantos92/carboard.git master

### Additional Notes:


---
# Environments
For the backend APIs, there will be 3 environments: DEV, UAT and PROD
- `DEV`: for local testing
- `UAT`: for client testing
- `PROD`: for users 


### Switching Environments
*to follow*


---
# Collaboration Workflow
*to follow*

---
# Guides
If you are unaware of certain tech, you can find basic information/commands in the guides below:
- Basics
    - [Git](http://rogerdudler.github.io/git-guide/)
        - useful commands:
            - prune all stale remotes: `git remote prune origin`
            - stash current modified/untracked files: `git stash`
            - recover stash: `git stash apply --index`
    - [Basic Git Workflow](https://about.gitlab.com/2016/10/25/gitlab-workflow-an-overview/)
    - [Markdown](http://commonmark.org/help/)
    - [TypeScript: Deep Dive](https://www.gitbook.com/book/basarat/typescript)
- Android
	- [Library] (https://developer.android.com/index.html)
            