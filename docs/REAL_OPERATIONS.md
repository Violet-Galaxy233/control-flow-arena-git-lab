# Control Flow Arena：真实操作清单

仓库地址：<https://github.com/Violet-Galaxy233/control-flow-arena-git-lab>

## 1. 下载仓库

```bash
git clone https://github.com/Violet-Galaxy233/control-flow-arena-git-lab.git
cd control-flow-arena-git-lab
```

- `clone`：复制远端仓库，同时建立名为 `origin` 的远端连接。
- `cd`：进入项目目录，不是 Git 命令。

## 2. 先观察，不修改

```bash
git status
git branch --all
git log --all --graph --decorate --oneline
```

- `status`：查看当前分支、工作区和暂存区。
- `branch --all`：列出本地及远端跟踪分支。
- `log`：查看提交；这里的选项把所有分支画成紧凑提交图。

## 3. 新建自己的任务分支

```bash
git switch -c feature/<你的名字>-welcome
```

- `switch`：切换分支。
- `-c`：先创建新分支，再切换过去。

按 [学生任务](STUDENT_TASK.md) 修改 `src/TerminalView.java`。

## 4. 检查并提交

```bash
git status
git diff
git add src/TerminalView.java
git diff --staged
git commit -m "增加战斗开始欢迎信息"
```

- `diff`：看尚未暂存的修改。
- `add`：把指定版本放入暂存区，决定下一次提交包含什么。
- `diff --staged`：检查将要提交的内容。
- `commit -m`：把暂存区保存成新提交，并填写提交说明。

## 5. 推送并创建 Pull Request

```bash
git push -u origin feature/<你的名字>-welcome
```

- `push`：把本地提交发送到 GitHub。
- `-u`：建立本地分支与远端分支的跟踪关系，之后可直接使用 `git push`。
- Pull Request：请求把你的分支合并到 `main`，用于说明、检查和讨论改动。

## 6. 查看本仓库预设案例

```bash
git diff main..feature/boss-rage
git diff main..bugfix/health-bar
git diff main..conflict/victory-message
```

- `feature/boss-rage`：规则调整与测试同步修改。
- `bugfix/health-bar`：一个很小但真实的显示修复。
- `conflict/victory-message`：与 `main` 修改了同一行，用来说明冲突来源。

## 课堂安全线

- 修改前先确认分支：`git status`。
- 提交前先检查：`git diff --staged`。
- 不用 `git add .` 代替思考。
- 已推送的公共提交优先用 `git revert` 撤销，不随意强推改写历史。
