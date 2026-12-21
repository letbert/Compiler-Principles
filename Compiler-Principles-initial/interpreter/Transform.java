package interpreter;

public class Transform {
    // 原点
    public double originX = 0;
    public double originY = 0;

    // 缩放比例
    public double scaleX = 1;
    public double scaleY = 1;

    // 旋转角度（弧度）
    public double rotation = 0;

    // 坐标变换
    public Point apply(Point point) {

        double cos = Math.cos(rotation);
        double sin = Math.sin(rotation);

        // 旋转
        double x = point.x * cos - point.y * sin;
        double y = point.x * sin + point.y * cos;

        // 缩放和平移 同时修正屏幕y轴方向
        x = x * scaleX + originX;
        y = originY-y*scaleY;

        return new Point(x, y);
    }
}
