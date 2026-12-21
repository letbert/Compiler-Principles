package scanner;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Scanner {
    private String source;
    private int line;
    private int pos;

    public int getPos(){
        return pos;
    }
    public int getLine(){
        return line;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    //关键字映射表,作为静态成员变量
    private static final Map<String,TokenType> KEYWORDS =
            new HashMap<>();

    static {
        KEYWORDS.put("ORIGIN",TokenType.ORIGIN);
        KEYWORDS.put("SCALE",TokenType.SCALE);
        KEYWORDS.put("ROT", TokenType.ROT);
        KEYWORDS.put("IS", TokenType.IS);
        KEYWORDS.put("FOR", TokenType.FOR);
        KEYWORDS.put("FROM", TokenType.FROM);
        KEYWORDS.put("TO", TokenType.TO);
        KEYWORDS.put("STEP", TokenType.STEP);
        KEYWORDS.put("DRAW", TokenType.DRAW);

        KEYWORDS.put("T", TokenType.T);
        KEYWORDS.put("PI", TokenType.PI);
        KEYWORDS.put("E", TokenType.E);

        KEYWORDS.put("SIN", TokenType.SIN);
        KEYWORDS.put("COS", TokenType.COS);
        KEYWORDS.put("TAN", TokenType.TAN);
        KEYWORDS.put("SQRT", TokenType.SQRT);
        KEYWORDS.put("EXP", TokenType.EXP);
        KEYWORDS.put("LN", TokenType.LN);
    }

    public Scanner(String source){
        this.source=source;
        this.line=1;
        this.pos=0;
    }

    //数字识别DFA
    private Token scanNumber(){
        int start =pos;
        boolean hasInteger=false;

        //读取整数部分
        while (pos<source.length()&&Character.isDigit(source.charAt(pos))){
            pos++;
            hasInteger=true;
        }

        //读取小数点及小数部分
        if(pos<source.length()&&source.charAt(pos)=='.'){
            pos++;

            while (pos<source.length()&&Character.isDigit(source.charAt(pos))){
                pos++;
            }

            //如果小数点前后都没有数字，则非法
            if(!hasInteger && pos==start+1){
                throw new RuntimeException("非法数字");
            }
        }

        String lexeme=source.substring(start,pos);

        return new Token(
          TokenType.CONST_ID,
          lexeme,
          line
        );
    }

    //实现标识符扫描方法
    private Token scanIdentifier(){
        int start=pos;

        //连续读取字母
        while (pos<source.length()&&Character.isLetter(source.charAt(pos))){
            pos++;
        }

        //获取完整标识符
        String lexeme=source.substring(start,pos);

        //统一转换为大写
        String key=lexeme.toUpperCase(Locale.ROOT);

        //查询关键字表
        TokenType type=KEYWORDS.get(key);

        //如果没找到，说明不是合法的预定义标识符
        if(type==null){
            throw new RuntimeException("第"+line+"行出现非法标识符："+lexeme);
        }

        return new Token(type,lexeme,line);
    }

    //处理运算符
    private Token scanOperator(){

        char ch=source.charAt(pos);

        pos++;
        switch (ch){
            case '+':
                return new Token(TokenType.PLUS,"+",line);

            case '-':
                return new Token(TokenType.MINUS,"-",line);

            case '/':
                return new Token(TokenType.DIV,"/",line);

            case '*':
               //判断是否为**
                if(pos<source.length()&&source.charAt(pos)=='*'){
                    pos++;
                    return new Token(TokenType.POWER,"**",line);
                }
                return new Token(TokenType.MUL,"*",line);
            default:
                throw new RuntimeException("第"+line+"行出现非法运算符"+ch);


        }
    }

    //识别分隔符
    private Token scanDelimiter(){

        char ch =source.charAt(pos);
        pos++;

        switch (ch){
            case ';':
                return new Token(TokenType.SEMICO,";",line);
            case ',':
                return new Token(TokenType.COMMA,",",line);
            case '(':
                return new Token(TokenType.L_BRACKET,"(",line);
            case ')':
                return new Token(TokenType.R_BRACKET,")",line);
            default:
                throw new RuntimeException("第"+line+"行出现非法分隔符："+ch);

        }
    }

    // 处理空白字符和注释
    private void skipWhitespaceAndComment() {

        while (pos < source.length()) {

            char ch = source.charAt(pos);

            // 处理空白字符
            if (ch == ' ' || ch == '\t' || ch == '\r') {
                pos++;
            } else if (ch == '\n') {
                line++;
                pos++;
            }

            // 处理 // 注释
            else if (ch == '/' && pos + 1 < source.length()
                    && source.charAt(pos + 1) == '/') {

                pos += 2;

                while (pos < source.length() && source.charAt(pos) != '\n') {
                    pos++;
                }
            }

            // 处理 -- 注释
            else if (ch == '-' && pos + 1 < source.length()
                    && source.charAt(pos + 1) == '-') {

                pos += 2;

                while (pos < source.length() && source.charAt(pos) != '\n') {
                    pos++;
                }
            }

            // 遇到其他字符，停止跳过
            else {
                break;
            }
        }
    }

    //整合所有 获取下一个Token
    public Token nextToken(){
        //跳过空白字符和注释
        skipWhitespaceAndComment();

        //判断是否到达文件末尾
        if(pos>=source.length()){
            return new Token(TokenType.EOF,"EOF",line);
        }

        //根据字符类型选择识别方法
        char ch=source.charAt(pos);

        if(Character.isDigit(ch)||ch=='.'){
            return scanNumber();
        }

        if(Character.isLetter(ch)){
            return scanIdentifier();
        }

        if(ch=='+'||ch=='-'||ch=='*'||ch=='/'){
            return scanOperator();
        }

        if(ch==';'||ch==','||ch=='('||ch==')'){
            return scanDelimiter();
        }

        //如果都无法识别，那么判定为非法字符
        throw new RuntimeException("第"+line+"行出现非法字符:"+ch);
    }
}
