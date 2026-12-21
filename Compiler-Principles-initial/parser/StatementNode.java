package parser;

import scanner.TokenType;

public class StatementNode {
    // 语句类型
    public TokenType type;

    // 保存语句中的表达式
    public ExprNode[] expressions;

    public StatementNode(TokenType type, ExprNode... expressions) {
        this.type = type;
        this.expressions = expressions;
    }
}
