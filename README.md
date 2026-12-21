# Compiler Principles — FPL Studio

一个基于 Java 实现的简单函数绘图语言解释器，是编译原理课程实验项目。

## 1. 项目简介

FPL Studio（Function Plotting Language Studio）是一个基于 Java Swing 的函数绘图语言解释器。

项目通过实现词法分析、语法分析和解释执行等基本过程，将用户输入的绘图语言程序转换为函数曲线，并通过图形界面展示绘图结果。

本项目在教师提供的部分基础框架上完成，主要用于学习和实践编译原理中的核心概念。

## 2. 项目状态

**当前状态：已完成基础功能，能够正常运行。**

目前实现的功能包括：

- 词法分析：识别关键字、常数、运算符及其他语言标记。
- 语法分析：根据绘图语言的语法规则解析输入程序。
- 语法树构建：使用节点结构表示表达式和程序语句。
- 解释执行：计算表达式并执行绘图指令。
- 坐标变换：支持坐标原点设置、缩放和旋转。
- 函数绘图：根据计算结果生成坐标点并绘制函数曲线。
- 图形界面：提供代码输入、程序运行和绘图结果展示功能。

## 3. 开发环境

| 项目 | 环境 |
|---|---|
| 开发语言 | Java |
| JDK | JDK 21 |
| 开发工具 | IntelliJ IDEA |
| 图形界面 | Java Swing |
| 项目类型 | Java 桌面应用程序 |

项目目前不依赖第三方 Java 库。

## 4. 安装与运行

### 4.1 环境准备

1. 安装 JDK 21。
2. 安装 IntelliJ IDEA。
3. 克隆或下载本项目。
4. 使用 IntelliJ IDEA 打开项目源码所在目录。

### 4.2 运行步骤

1. 使用 IntelliJ IDEA 打开项目。
2. 确认项目 SDK 设置为 JDK 21。
3. 找到 `GUI/MainWindow.java`。
4. 运行其中的 `main()` 方法。
5. 程序启动后，在代码编辑区域输入绘图语言程序。
6. 点击运行按钮，即可查看函数绘图结果。

## 5. 使用示例

以下是一个简单的正弦函数绘图程序：

```text
ORIGIN IS (400,300);
SCALE IS (80,80);
ROT IS 0;
FOR T FROM -6.28 TO 6.28 STEP 0.01
DRAW (T,SIN(T));
```

程序通过设置坐标原点、缩放比例和旋转角度，指定参数 T 的变化范围及步长，最终绘制正弦函数曲线。

目前支持的主要数学运算和函数包括：

- 基本运算：加、减、乘、除、乘方。
- 数学函数：SIN、COS、TAN、SQRT、EXP、LN。
- 数学常量：PI、E。

## 6. 项目结构

```text
Compiler-Principles/
│
├── GUI/
│   └── MainWindow.java
│
├── scanner/
│   ├── Scanner.java
│   ├── Token.java
│   ├── TokenType.java
│   └── TestScanner.java
│
├── parser/
│   ├── Parser.java
│   ├── ExprNode.java
│   ├── ProgramNode.java
│   └── StatementNode.java
│
├── interpreter/
│   ├── Interpreter.java
│   ├── Point.java
│   ├── Transform.java
│   ├── PlotPanel.java
│   └── PlotWindow.java
│
├── Main.java
├── README.md
├── LICENSE
├── compliance-analysis.md
└── THIRD_PARTY_NOTICES.md
```

主要模块说明：

| 模块 | 主要职责 |
|---|---|
| scanner | 负责源程序的词法分析 |
| parser | 负责语法分析和语法树构建 |
| interpreter | 负责语法树解释执行及坐标计算 |
| GUI | 提供程序输入和交互界面 |

## 7. 如何贡献

欢迎对项目提出建议和改进意见。

如果发现程序运行问题或有功能改进建议，可以通过 GitHub Issues 提交问题，说明问题现象、复现步骤及预期结果。

如果希望参与代码改进，可以先说明修改内容，再提交相应的 Pull Request。

## 8. 第三方来源说明

本项目在教师提供的部分基础框架上完成。

对于教师提供的代码框架及其他可能涉及第三方权利的内容，应尊重原作者的著作权和相关使用要求。

目前不将教师提供的基础框架视为本人独立创作的全部成果。项目公开及许可证适用范围以相关授权情况为准。

详细来源说明见 `THIRD_PARTY_NOTICES.md`。

## 9. 许可证

本项目的许可证选择及适用范围正在确认中。

在明确教师提供框架的公开和再许可权限之前，不对整个项目作出未经确认的开源授权。

详细分析见 `compliance-analysis.md`。

---

**项目用途：** 编译原理课程学习与实践。

**开发语言：** Java

**运行环境：** JDK 21
