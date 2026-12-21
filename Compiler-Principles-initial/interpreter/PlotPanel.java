package interpreter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PlotPanel extends JPanel {
    private List<List<Point>> curves;
    public PlotPanel(List<List<Point>> curves){
        this.curves=curves;
        setBackground(Color.WHITE);
    }

    public void setCurves(List<List<Point>> curves) {
        this.curves = curves;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        // 抗锯齿
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        // 坐标轴位置
        int originX = 400;
        int originY = 300;

        // =========================
        // 1. 绘制背景网格
        // =========================

        g2.setColor(new Color(235, 239, 245));
        g2.setStroke(new BasicStroke(1));

        // 竖直网格线
        for (int x = 0; x < width; x += 50) {
            if (x != originX) {
                g2.drawLine(x, 0, x, height);
            }
        }

        // 水平网格线
        for (int y = 0; y < height; y += 50) {
            if (y != originY) {
                g2.drawLine(0, y, width, y);
            }
        }

        // =========================
        // 2. 绘制坐标轴
        // =========================

        g2.setColor(new Color(51, 65, 85));
        g2.setStroke(new BasicStroke(2));

        // X轴
        g2.drawLine(0, originY, width - 5, originY);

        // Y轴
        g2.drawLine(originX, height, originX, 5);

        // X轴箭头
        g2.drawLine(width - 15, originY - 6, width - 5, originY);
        g2.drawLine(width - 15, originY + 6, width - 5, originY);

        // Y轴箭头
        g2.drawLine(originX - 6, 15, originX, 5);
        g2.drawLine(originX + 6, 15, originX, 5);

        // 坐标轴名称
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString("X", width - 25, originY - 12);
        g2.drawString("Y", originX + 12, 20);

        // =========================
        // 3. 绘制刻度和数字
        // =========================

        g2.setColor(new Color(100, 116, 139));
        g2.setStroke(new BasicStroke(1));
        g2.setFont(new Font("Arial", Font.PLAIN, 12));

        // X轴刻度
        for (int x = 50; x < width; x += 50) {
            g2.drawLine(x, originY - 4, x, originY + 4);

            if (x != originX) {
                double value = (x - originX) / 100.0;
                g2.drawString(
                        String.format("%.1f", value),
                        x - 12,
                        originY + 20
                );
            }
        }

        // Y轴刻度
        for (int y = 50; y < height; y += 50) {
            g2.drawLine(originX - 4, y, originX + 4, y);

            if (y != originY) {
                double value = (originY - y) / 100.0;
                g2.drawString(
                        String.format("%.1f", value),
                        originX + 10,
                        y + 5
                );
            }
        }

        // 原点
        g2.drawString("0", originX - 15, originY + 18);

        // =========================
        // 4. 绘制函数曲线
        // =========================

        Color[] colors = {
                new Color(37, 99, 235),
                new Color(220, 38, 38),
                new Color(22, 163, 74),
                new Color(147, 51, 234),
                new Color(234, 88, 12),
                new Color(8, 145, 178)
        };

        g2.setStroke(new BasicStroke(
                2.2f,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        int totalPoints = 0;

        for (int c = 0; c < curves.size(); c++) {

            List<Point> curve = curves.get(c);

            totalPoints += curve.size();

            g2.setColor(colors[c % colors.length]);

            for (int i = 1; i < curve.size(); i++) {

                Point p1 = curve.get(i - 1);
                Point p2 = curve.get(i);

                g2.drawLine(
                        (int) p1.x,
                        (int) p1.y,
                        (int) p2.x,
                        (int) p2.y
                );
            }
        }

        // =========================
        // 5. 绘制曲线图例
        // =========================

        int legendX = 15;
        int legendY = 15;
        int legendHeight = curves.size() * 25 + 16;

        // 图例背景
        g2.setColor(new Color(255, 255, 255, 220));
        g2.fillRoundRect(
                legendX,
                legendY,
                110,
                legendHeight,
                10,
                10
        );

        // 图例文字
        g2.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));

        for (int i = 0; i < curves.size(); i++) {

            int y = legendY + 23 + i * 25;

            // 对应曲线颜色
            g2.setColor(colors[i % colors.length]);

            // 绘制颜色标记
            g2.setStroke(new BasicStroke(3));
            g2.drawLine(legendX + 10, y - 4, legendX + 30, y - 4);

            // 绘制曲线名称
            g2.setColor(new Color(51, 65, 85));
            g2.drawString("曲线 " + (i + 1), legendX + 40, y);
        }

        // =========================
        // 6. 绘制右上角信息
        // =========================

        g2.setColor(new Color(255, 255, 255, 220));
        g2.fillRoundRect(width - 185, 15, 165, 55, 10, 10);

        g2.setColor(new Color(51, 65, 85));
        g2.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));

        g2.drawString("曲线数量：" + curves.size(), width - 170, 38);
        g2.drawString("采样点数：" + totalPoints, width - 170, 57);

        g2.dispose();
    }


}
