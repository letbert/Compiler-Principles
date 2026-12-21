package interpreter;

import parser.ExprNode;
import parser.ProgramNode;
import scanner.TokenType;
import parser.StatementNode;

import java.util.ArrayList;
import java.util.List;


public class Interpreter {

    private Transform transform = new Transform();
    //运算
    public double evaluate(ExprNode node) {

        // 防止空节点
        if (node == null) {
            throw new RuntimeException("表达式节点为空！");
        }

        // 根据节点类型进行计算
        switch (node.opCode) {

            // 常数
            case CONST_ID:
                return node.value;

            // 参数 T
            case T:
                return node.parameter[0];

            // 加法
            case PLUS:
                return evaluate(node.left) + evaluate(node.right);

            // 减法
            case MINUS:
                return evaluate(node.left) - evaluate(node.right);

            // 乘法
            case MUL:
                return evaluate(node.left) * evaluate(node.right);

            // 除法
            case DIV:
                return evaluate(node.left) / evaluate(node.right);

            // 乘方
            case POWER:
                return Math.pow(
                        evaluate(node.left),
                        evaluate(node.right)
                );

            // 正弦
            case SIN:
                return Math.sin(evaluate(node.left));

            // 余弦
            case COS:
                return Math.cos(evaluate(node.left));

            // 正切
            case TAN:
                return Math.tan(evaluate(node.left));

            // 平方根
            case SQRT:
                return Math.sqrt(evaluate(node.left));

            // 指数函数
            case EXP:
                return Math.exp(evaluate(node.left));

            // 自然对数
            case LN:
                return Math.log(evaluate(node.left));

            default:
                throw new RuntimeException(
                        "无法计算的节点类型：" + node.opCode
                );
        }
    }

    //设置参数T
    public void setT(double value) {
        ExprNode.setTValue(value);
    }

    //实现For循环计算 FOR T FROM X TO Y STEP Z DRAW(T,T*T)
    public List<Point> executeFor(StatementNode statement) {

        if (statement.type != TokenType.FOR) {
            throw new RuntimeException("当前语句不是 FOR 语句！");
        }

        // 读取循环参数
        double start = evaluate(statement.expressions[0]);
        double end = evaluate(statement.expressions[1]);
        double step = evaluate(statement.expressions[2]);

        // 检查步长
        if (step == 0) {
            throw new RuntimeException("FOR 循环步长不能为 0！");
        }

        // 保存绘图坐标
        List<Point> points = new ArrayList<>();

        // 执行循环
        for (double t = start;
             step > 0 ? t <= end : t >= end;
             t += step) {

            setT(t);

            double x = evaluate(statement.expressions[3]);
            double y = evaluate(statement.expressions[4]);

            points.add(new Point(x, y));
        }

        return points;
    }

    //提供坐标变换参数
    public void configure(StatementNode statement) {

        switch (statement.type) {

            // 设置坐标原点
            case ORIGIN:
                transform.originX = evaluate(statement.expressions[0]);
                transform.originY = evaluate(statement.expressions[1]);
                break;

            // 设置缩放比例
            case SCALE:
                transform.scaleX = evaluate(statement.expressions[0]);
                transform.scaleY = evaluate(statement.expressions[1]);
                break;

            // 设置旋转角度
            case ROT:
                transform.rotation = evaluate(statement.expressions[0]);
                break;

            default:
                throw new RuntimeException("不支持的坐标设置语句：" + statement.type);
        }
    }
    //添加坐标变换接口 外部可以把for生成的坐标交给transform处理
    public Point transformPoint(Point point) {
        return transform.apply(point);
    }

    //整合以上函数执行

    public List<List<Point>> execute(ProgramNode program) {

        List<List<Point>> allCurves = new ArrayList<>();

        for (StatementNode statement : program.statements) {

            switch (statement.type) {

                case ORIGIN:
                case SCALE:
                case ROT:
                    configure(statement);
                    break;

                case FOR:
                    List<Point> points = executeFor(statement);

                    // 创建一条独立曲线
                    List<Point> curve = new ArrayList<>();

                    // 对每个点进行坐标变换
                    for (Point point : points) {
                        curve.add(transformPoint(point));
                    }

                    allCurves.add(curve);
                    break;

                default:
                    throw new RuntimeException(
                            "不支持的语句类型：" + statement.type
                    );
            }
        }

        return allCurves;
    }

}
