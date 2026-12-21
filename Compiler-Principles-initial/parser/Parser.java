package parser;

import scanner.Scanner;
import scanner.Token;
import scanner.TokenType;

public class Parser {

    //词法分析器
    private Scanner scanner;

    //当前正在分析的Token
    private Token token;

    //构造函数
    public Parser(String source){
        scanner=new Scanner(source);
        fetchToken();
    }

    public void parse() {
        program();
    }


    public ProgramNode program() {
        ProgramNode program = new ProgramNode();

        while (token.getType() != TokenType.EOF) {
            StatementNode statement = statement();

            program.addStatement(statement);

            matchToken(TokenType.SEMICO);
        }

        return program;
    }



    private StatementNode statement() {
        switch (token.getType()) {
            case ORIGIN:
                return originStatement();

            case SCALE:
                return scaleStatement();

            case ROT:
                return rotStatement();

            case FOR:
                return forStatement();

            default:
                syntaxError("无法识别的语句类型：" + token.getType());
                return null;
        }
    }



    //不同语句的处理方法

    private StatementNode originStatement() {
        matchToken(TokenType.ORIGIN);
        matchToken(TokenType.IS);
        matchToken(TokenType.L_BRACKET);

        ExprNode x = expression();

        matchToken(TokenType.COMMA);

        ExprNode y = expression();

        matchToken(TokenType.R_BRACKET);

        return new StatementNode(TokenType.ORIGIN, x, y);
    }



    private StatementNode scaleStatement() {
        matchToken(TokenType.SCALE);
        matchToken(TokenType.IS);
        matchToken(TokenType.L_BRACKET);

        ExprNode x = expression();

        matchToken(TokenType.COMMA);

        ExprNode y = expression();

        matchToken(TokenType.R_BRACKET);

        return new StatementNode(TokenType.SCALE, x, y);
    }



    private StatementNode rotStatement() {
        matchToken(TokenType.ROT);
        matchToken(TokenType.IS);

        ExprNode angle = expression();

        return new StatementNode(TokenType.ROT, angle);
    }



    private StatementNode forStatement() {
        matchToken(TokenType.FOR);
        matchToken(TokenType.T);
        matchToken(TokenType.FROM);

        ExprNode start = expression();

        matchToken(TokenType.TO);

        ExprNode end = expression();

        matchToken(TokenType.STEP);

        ExprNode step = expression();

        matchToken(TokenType.DRAW);
        matchToken(TokenType.L_BRACKET);

        ExprNode x = expression();

        matchToken(TokenType.COMMA);

        ExprNode y = expression();

        matchToken(TokenType.R_BRACKET);

        return new StatementNode(
                TokenType.FOR,
                start, end, step, x, y
        );
    }



    //处理+-计算
    private ExprNode expression() {
        ExprNode left, right;
        TokenType op;

        // 首先解析一个 Term
        left = term();

        // 循环处理后续的 + 和 -
        while (token.getType() == TokenType.PLUS
                || token.getType() == TokenType.MINUS) {

            // 保存当前运算符
            op = token.getType();

            // 匹配并读取下一个 Token
            matchToken(op);

            // 解析右侧的 Term
            right = term();

            // 构造新的语法树，将原来的 left 作为左孩子
            left = ExprNode.makeBinary(op, left, right);
        }

        return left;
    }
    //处理*/计算
    private ExprNode term() {
        ExprNode left, right;
        TokenType op;

        // 首先解析一个 Factor
        left = factor();

        // 循环处理后续的 * 和 /
        while (token.getType() == TokenType.MUL
                || token.getType() == TokenType.DIV) {

            // 保存当前运算符
            op = token.getType();

            // 匹配运算符
            matchToken(op);

            // 解析右侧的 Factor
            right = factor();

            // 构造新的语法树
            left = ExprNode.makeBinary(op, left, right);
        }

        return left;
    }
    //处理一元正负号
    private ExprNode factor() {

        // 一元正号
        if (token.getType() == TokenType.PLUS) {
            matchToken(TokenType.PLUS);
            ExprNode child = factor();
            return ExprNode.makeUnaryPlus(child);
        }

        // 一元负号
        else if (token.getType() == TokenType.MINUS) {
            matchToken(TokenType.MINUS);
            ExprNode child = factor();
            return ExprNode.makeUnaryMinus(child);
        }

        // 没有一元正负号，交给 Component 处理
        else {
            return component();
        }
    }
    //处理乘方**运算
    private ExprNode component() {

        // 先解析左侧的 Atom
        ExprNode left = atom();

        // 如果遇到乘方运算符
        if (token.getType() == TokenType.POWER) {
            matchToken(TokenType.POWER);

            // 递归解析右侧的 Component
            ExprNode right = component();

            // 构建乘方表达式节点
            return ExprNode.makeBinary(TokenType.POWER, left, right);
        }

        // 没有乘方运算符，直接返回 Atom
        return left;
    }
    //识别常数、参数T、函数调用和括号表达式
    private ExprNode atom() {
        switch (token.getType()) {

            // 普通常数
            case CONST_ID: {
                double value = Double.parseDouble(token.getLexeme());
                matchToken(TokenType.CONST_ID);
                return ExprNode.makeConst(value);
            }

            // 圆周率 PI
            case PI: {
                matchToken(TokenType.PI);
                return ExprNode.makeConst(Math.PI);
            }

            // 自然常数 E
            case E: {
                matchToken(TokenType.E);
                return ExprNode.makeConst(Math.E);
            }

            // 参数 T
            case T: {
                matchToken(TokenType.T);
                return ExprNode.makeT();
            }

            // 函数调用
            case SIN:
            case COS:
            case TAN:
            case SQRT:
            case EXP:
            case LN: {
                TokenType functionType = token.getType();

                matchToken(functionType);
                matchToken(TokenType.L_BRACKET);

                ExprNode child = expression();

                matchToken(TokenType.R_BRACKET);

                return ExprNode.makeFunction(functionType, child);
            }

            // 括号表达式
            case L_BRACKET: {
                matchToken(TokenType.L_BRACKET);

                ExprNode child = expression();

                matchToken(TokenType.R_BRACKET);

                return child;
            }

            // 其他情况均为非法记号
            default:
                syntaxError("表达式中出现非法记号：" + token.getType());
                return null;
        }
    }

    //获取下一个Token
    private void fetchToken(){
        token=scanner.nextToken();
    }

    //匹配指定类型的Token
    private void matchToken(TokenType expected){
        if(token.getType()==expected){
            //匹配成功，读取下一个Token
            fetchToken();
        }else{
            //匹配失败，报告语法错误
            syntaxError(
                    "期望"+expected+",但实际遇到"+token.getType()
            );
        }
    }
    //语法错误处理
    private void syntaxError(String message) {
        throw new RuntimeException("第"+token.getLine()+"行语法错误:"+message);
    }

    //测试方法
    public ExprNode testExpression(){
        ExprNode root =expression();

        //表达式解析完成后，正好到达文件末尾
        matchToken(TokenType.EOF);
        return root;
    }
}
