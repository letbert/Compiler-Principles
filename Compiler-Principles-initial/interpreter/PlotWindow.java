package interpreter;

import javax.swing.*;
import java.util.List;

public class PlotWindow {
    private static JFrame frame;
    private static PlotPanel panel;

    public static void show(List<List<Point>> curves) {

        if (frame == null) {

            frame = new JFrame("FPL 函数绘图结果");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setLocationRelativeTo(null);
        }

        // 更新绘图数据
        if (panel == null) {
            panel = new PlotPanel(curves);
            frame.add(panel);
        } else {
            panel.setCurves(curves);
        }

        // 重新绘制
        panel.repaint();

        frame.setVisible(true);
        frame.toFront();
    }
}
