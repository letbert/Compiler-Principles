# Compiler Principles — FPL Studio

一个基于 Java Swing 的函数绘图语言（Function Plotting Language，FPL）解释器课程项目。项目包含词法分析、语法分析、解释执行和图形绘制等模块。

> **项目状态：** 课程实验项目，当前版本可以启动图形界面并绘制函数曲线。项目是在教师提供的部分基础框架上完成和扩展的，并非所有代码均由仓库维护者从零编写。

## 功能模块

- **词法分析（scanner）**：读取源程序并识别词法单元。
- **语法分析（parser）**：根据语言语法组织程序结构。
- **解释执行（interpreter）**：执行解析后的绘图语句并生成曲线坐标。
- **图形界面（GUI）**：使用 Java Swing 提供代码输入和绘图展示界面。

## 项目结构

```text
Compiler-Principles/
├── GUI/                 # 图形界面
├── interpreter/         # 解释执行与绘图
├── parser/              # 语法分析
├── scanner/             # 词法分析
├── Main.java            # 原始入口文件（当前未实现启动逻辑）
├── README.md
├── compliance-analysis.md
├── THIRD_PARTY_NOTICES.md
└── .gitignore
```

## 环境要求

- 安装 JDK（建议使用 JDK 8 或更高版本）。
- 使用支持 Java 的 IDE，或通过命令行编译运行。

## 编译与运行

在仓库根目录打开终端。

**Windows（PowerShell）**：

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out GUI.MainWindow
```

**macOS / Linux**：

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find . -name '*.java')
java -cp out GUI.MainWindow
```

运行后会打开 FPL Studio 图形界面。`scanner.TestScanner` 和 `parser.ParserTest` 是各自模块的测试入口；其中 `parser.ParserTest` 会尝试打开绘图窗口，因此需要图形桌面环境。

## 示例绘图程序

```text
ORIGIN IS (400,300);
SCALE IS (80,80);
ROT IS PI/6;
FOR T FROM -3 TO 3 STEP 0.01
DRAW (T,T**2);
```

该示例使用循环变量 `T` 绘制抛物线，并设置绘图原点、缩放比例和旋转角度。

## 项目来源与贡献说明

本项目为编译原理课程实验。部分基础框架由课程教师提供，仓库维护者在此基础上完成、调整或扩展相关功能。具体代码归属及可再分发范围以课程要求和原始授权为准。

## 第三方内容

目前尚未在本仓库中确认额外引入第三方代码或素材。若后续加入外部代码、图片、字体或其他资源，将在 `THIRD_PARTY_NOTICES.md` 中补充来源、许可证及使用说明。教师提供的基础框架不等同于第三方开源许可，公开前需确认其分发授权。

## 许可证

本仓库当前尚未声明统一开源许可证。由于项目包含教师提供的基础框架，需先确认该部分代码是否允许公开分发及采用何种许可证，再决定许可证适用范围。请勿将本仓库当前状态理解为已获得对全部代码进行再许可的授权。
