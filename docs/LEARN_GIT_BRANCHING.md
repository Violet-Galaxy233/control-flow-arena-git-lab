# Learn Git Branching：原理演示路线

入口：[Learn Git Branching 中文版](https://learngitbranching.js.org/?locale=zh_CN)

目标不是背命令，而是先看懂三个对象：

- **commit**：一次项目快照，有唯一编号，并指向父提交。
- **branch**：一个会移动的名字，通常指向该分支最新提交。
- **HEAD**：你当前所在位置；通常指向某个分支，分离时直接指向某个提交。

## 推荐演示顺序

### 1. `git commit`：提交图为什么向前长

先画 `main -> C1`，让学生预测提交后谁移动。执行 `git commit` 后，新提交 `C2` 指向 `C1`，`main` 和 `HEAD` 一起移动到 `C2`。

### 2. `git branch feature`：创建的是指针，不是代码副本

新分支最初与当前分支指向同一个提交。创建分支很快，因为 Git 只增加了一个名字。

### 3. `git switch feature`：切换的是 HEAD 和工作区

`HEAD` 改为指向 `feature`，工作区恢复成该提交对应的文件状态。旧写法 `git checkout feature` 也常见。

### 4. 分叉：两个分支各自提交

在 `feature` 提交一次，再切回 `main` 提交一次。让学生指出共同祖先、两个分支的最新提交以及当前 `HEAD`。

### 5. `git merge feature`：保留分叉历史

没有分叉时可能只发生 fast-forward；两边都有新提交时，Git 通常创建一个有两个父提交的 merge commit。

### 6. `git rebase main`：重放提交

Git 把当前分支独有的提交复制到 `main` 后面，因此提交编号会改变。强调：不要随意 rebase 已被多人使用的公共历史。

### 7. `git reset` 与 `git revert`：移动历史和新增反向提交

- `reset` 移动当前分支指针，适合整理尚未共享的本地历史。
- `revert` 新建一个抵消旧改动的提交，适合已经推送的公共历史。

## 每一步都问三个问题

1. 新提交的父提交是谁？
2. 哪个分支指针移动了？
3. `HEAD` 现在指向哪里？

## 与本仓库对应

```bash
git log --all --graph --decorate --oneline
git show classroom-start
git diff main..feature/boss-rage
git diff main..bugfix/health-bar
```

先在 Learn Git Branching 观察抽象提交图，再用这些命令检查真实 Java 项目。
