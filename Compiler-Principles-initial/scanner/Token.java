package scanner;

public class Token {

    //Token的类别
    private TokenType type;

    //Token在源代码中的原始文本
    private String lexeme;

    //Token所在的行号
    private int line;

    //构造方法
    public Token(TokenType type,String lexeme,int line){
        this.type=type;
        this.lexeme=lexeme;
        this.line=line;
    }

    //获取Token类别
    public TokenType getType() {
        return type;
    }

    //获取原始文本
    public String getLexeme() {
        return lexeme;
    }

    //获取行号
    public int getLine() {
        return line;
    }

    //输出Token信息
    @Override
    public String toString(){
        return "Token{"+
                "type="+type+
                ",lexeme="+lexeme+ "\'" +
                ",line="+line+"}";


    }
}
