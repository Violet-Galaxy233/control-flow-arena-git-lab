# Control Flow Arena Git Lab

第四课 Git 与 GitHub 的真实操作演示仓库。项目延续第三课的终端 Boss 战。

本仓库只承担三件事：

1. 配合 [Learn Git Branching](https://learngitbranching.js.org/?locale=zh_CN) 解释 Git 内部原理。
2. 用真实的提交、分支和 Pull Request 演示 GitHub 操作。
3. 连接 [GitHub Skills](https://skills.github.com/) 作为课后训练。

## 编译与运行

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main battle
java -cp out Main test
```

## 本仓库用于练习

- 查看工作区与暂存区状态
- 阅读提交历史与代码差异
- 创建功能分支
- 推送分支并创建 Pull Request
- 在安全环境中观察合并冲突

## 三个入口

- [Learn Git Branching 原理演示路线](docs/LEARN_GIT_BRANCHING.md)
- [Control Flow Arena 真实操作清单](docs/REAL_OPERATIONS.md)
- [GitHub Skills 课后训练](docs/GITHUB_SKILLS_HOMEWORK.md)
- [学生动手任务](docs/STUDENT_TASK.md)

> 演示时先让学生预测 `HEAD`、分支指针和提交图会怎样变化，再执行命令验证。
