package parser;

import interpreter.Interpreter;
import interpreter.PlotWindow;
import interpreter.Point;

import java.util.List;

public class ParserTest {
    public static void main(String[] args) {
        String source =
                "ORIGIN IS (400,300);" +
                        "SCALE IS (80,80);" +
                        "ROT IS PI/6;" +
                        "FOR T FROM -3 TO 3 STEP 0.01 " +
                        "DRAW (T,T**2);";

        // 解析程序
        Parser parser = new Parser(source);
        ProgramNode program = parser.program();

        // 执行程序
        Interpreter interpreter = new Interpreter();
        List<List<Point>> curves = interpreter.execute(program);

        System.out.println("生成坐标数量：" + curves.size());

        // 显示绘图窗口
        PlotWindow.show(curves);
    }
}
