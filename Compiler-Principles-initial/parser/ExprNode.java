package parser;

import scanner.TokenType;

public class ExprNode {
    //当前节点代表的运算符或操作类型
    public TokenType opCode;

    //二元运算节点：左孩子和右孩子
    public ExprNode left;
    public ExprNode right;

    //函数调用节点
    public String functionName;

    //常数节点
    public double value;

    //参数T 后续会由解释器动态赋值
    public double[] parameter;
    //所有T节点共享同一个存储空间
    private static final double[] T_VALUE = {0.0};

    //构造函数
    public ExprNode(TokenType opCode){
        this.opCode=opCode;
    }


    //创建常数节点
    public static ExprNode makeConst(double value){
        ExprNode node = new ExprNode(TokenType.CONST_ID);
        node.value=value;
        return node;
    }
    //创建T节点
    public static ExprNode makeT(){
        ExprNode node=new ExprNode(TokenType.T);
        node.parameter=T_VALUE;
        return node;
    }
    //创建二元运算节点
    public static ExprNode makeBinary(TokenType opCode,ExprNode left,ExprNode right){
        ExprNode node =new ExprNode(opCode);
        node.left=left;
        node.right=right;
        return node;
    }
    //创建函数调用节点
    public static ExprNode makeFunction(TokenType functionType,ExprNode child){
        ExprNode node =new ExprNode(functionType);
        node.left=child;
        return node;
    }
    //一元正号：+E等价于E
    public static ExprNode makeUnaryPlus(ExprNode child){
        return child;
    }
    //一元负号：-E等价于0-E
    public static ExprNode makeUnaryMinus(ExprNode child){
        ExprNode zero=makeConst(0);
        return makeBinary(TokenType.MINUS,zero,child);
    }
    //设置参数T的值
    public static void setTValue(double value){
        T_VALUE[0]=value;
    }
}
