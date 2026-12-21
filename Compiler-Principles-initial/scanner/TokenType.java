package scanner;

public enum TokenType {
    //保留字
    ORIGIN,
    SCALE,
    ROT,
    IS,
    FOR,
    FROM,
    TO,
    STEP,
    DRAW,

    //常数和参数
    CONST_ID,
    T,

    //数学常量
    PI,
    E,

    //数学函数
    SIN,
    COS,
    TAN,
    SQRT,
    EXP,
    LN,

    //运算符
    PLUS,
    MINUS,
    MUL,
    DIV,
    POWER,//**

    //分隔符
    SEMICO,
    COMMA,
    L_BRACKET,
    R_BRACKET,

    //文件结束标记
    EOF
}
