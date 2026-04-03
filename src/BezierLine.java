import com.jogamp.opengl.GL2;
import java.util.ArrayList;
import java.util.List;

public class BezierLine {
    List<Point3D> points;
    Point3D pointSize = new Point3D(0.1, 0.1, 0.1);
    Color lineColor = Color.RED, pointColor = Color.GREEN;
    int bezierCount = 20;

    public BezierLine(Point3D p0) {
        points = new ArrayList<>();
        points.add(p0);
    }

    public BezierLine(List<Point3D> points) {
        this.points = points;
    }

    public void drawBezierPoints(int count, GL2 gl) {
        if (count <= 1) return;
        Point3D[] resPoints = BezierPoints(points, count);
        if (resPoints.length == 0) return;

        int r = 1;
        
        lineColor.glSetThisColor(gl);
        Point3D lastPoint = null;
        Point3D size = new Point3D(0.05, 0.05, 0.05);
        for (Point3D point : resPoints) {
            gl.glVertex3d(0.05 - point.x, 0.05 - point.y, 0.05 - point.z);
            
            drawCube(size, point, gl);
            //if (lastPoint != null) g.drawLine(lastPoint.x, lastPoint.y, point.x, point.y);
            
            lastPoint = point;
        }
        pointColor.glSetThisColor(gl);
        for (Point3D point : points) {
            drawCube(pointSize, point, gl);
        }
    }

    public void drawYaws(GL2 gl) {
        pointColor.glSetThisColor(gl);
        for (Point3D point : points) {
            drawCube(pointSize, point, gl);
        }
    }

    public static void drawCube(Point3D size, Point3D centerPos, GL2 gl) {
        size = Point3D.multiply(size, 0.5);
        gl.glBegin(gl.GL_QUADS);
            gl.glVertex3d( size.x + centerPos.x, size.y + centerPos.y, size.z + centerPos.z);
        	gl.glVertex3d( size.x + centerPos.x,-size.y + centerPos.y, size.z + centerPos.z);
	        gl.glVertex3d(-size.x + centerPos.x,-size.y + centerPos.y, size.z + centerPos.z);
        	gl.glVertex3d(-size.x + centerPos.x, size.y + centerPos.y, size.z + centerPos.z);

            gl.glVertex3d( size.x + centerPos.x, size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d( size.x + centerPos.x,-size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x,-size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x, size.y + centerPos.y, -size.z + centerPos.z);

            gl.glVertex3d(size.x + centerPos.x, size.y + centerPos.y,  size.z + centerPos.z);
            gl.glVertex3d(size.x + centerPos.x,-size.y + centerPos.y,  size.z + centerPos.z);
            gl.glVertex3d(size.x + centerPos.x,-size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d(size.x + centerPos.x, size.y + centerPos.y, -size.z + centerPos.z);

            gl.glVertex3d(-size.x + centerPos.x, size.y + centerPos.y,  size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x,-size.y + centerPos.y,  size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x,-size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x, size.y + centerPos.y, -size.z + centerPos.z);

            gl.glVertex3d(size.x + centerPos.x, size.y + centerPos.y,  size.z + centerPos.z);
            gl.glVertex3d(size.x + centerPos.x,size.y + centerPos.y,  -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x,size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x, size.y + centerPos.y, size.z + centerPos.z);

            gl.glVertex3d( size.x + centerPos.x,-size.y + centerPos.y,  size.z + centerPos.z);
            gl.glVertex3d( size.x + centerPos.x,-size.y + centerPos.y,  -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x,-size.y + centerPos.y, -size.z + centerPos.z);
            gl.glVertex3d(-size.x + centerPos.x,-size.y + centerPos.y, size.z + centerPos.z);

        gl.glEnd();
    }
    
    /*public void drawDottedLine(int x1, int y1, int x2, int y2, int len, Graphics g) {
        if (len <= 0) return;
        double lineLen = (x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1);
        int count = (int) (lineLen / (len * len));
        if (count < 7) count = 7;

        double dx = (double) (x2 - x1) / count, dy = (double) (y2 - y1) / count;
        double lastX = x1, lastY = y1, newX, newY;

        for (int i = 0; i < count; i += 2) {
            newX = lastX + dx;
            newY = lastY + dy;
            g.drawLine((int) lastX, (int) lastY, (int) newX, (int) newY);
            lastX = newX + dx;
            lastY = newY + dy;
        }
    }*/

    public Point3D[] BezierPoints(List<Point3D> ys, int count) {
        if (ys.isEmpty()) return new Point3D[0];

        double k = 1. / (count - 1);
        int n = ys.size(), cnt = n * (n + 1) / 2;
        Point3D[] res = new Point3D[count];
        Point3D[] arrY = new Point3D[cnt];

        for (int i = 0; i < n; i++)
            arrY[i] = ys.get(i).copy();

        double x = 0, mx = 1;
        int pos = n, index = 0;
        res[0] = ys.get(0);

        for (int c = 1; c < count - 1; c++) {
            x += k;
            mx -= k;
            for (int j = n - 1; j > 0; j--) {
                for (int i = 0; i < j; i++) {
                    arrY[pos] = Point3D.add(Point3D.multiply(arrY[index], mx), Point3D.multiply(arrY[index + 1], x));
                    index++;
                    pos++;
                }
                index++;
            }
            res[c] = arrY[cnt - 1].copy();
            pos = n;
            index = 0;
        }
        res[count - 1] = ys.get(ys.size() - 1);
        return res;
    }

    public Point3D[] getDerivative(double x) {
        if (points.size() < 2) return new Point3D[]{new Point3D(0, 0, 0), new Point3D(0, 0, 0)};

        int n = points.size(), cnt = n * (n + 1) / 2;
        Point3D[] arrY = new Point3D[cnt];
        int pos = n, index = 0;
        double mx = 1 - x;

        for (int i = 0; i < n; i++)
            arrY[i] = points.get(i).copy();

        for (int j = n - 1; j > 0; j--) {
            for (int i = 0; i < j; i++) {
                arrY[pos] = Point3D.add(Point3D.multiply(arrY[index], mx), Point3D.multiply(arrY[index + 1], x));
                index++;
                pos++;
            }
            index++;
        }
        return new Point3D[]{
                new Point3D((arrY[cnt - 2].x - arrY[cnt - 3].x) * n, 
                        (arrY[cnt - 2].y - arrY[cnt - 3].y) * n, 
                        (arrY[cnt - 2].z - arrY[cnt - 3].z) * n),
                arrY[cnt - 1].copy()
        };
    }

    /*public boolean drawTangent(double t, Color lineColor, Graphics g, int width, int height) {
        if (t < 0 || t > 1) return false;

        Point3D[] der = getDerivative(t);
        if (der[0].x == 0 && der[0].y == 0) return false;


        g.setColor(lineColor);
        if (Math.abs(der[0].x) <= 1e-5) {
            if (Math.abs(der[0].y) <= 1e-5) return false;
            double k = der[0].x / der[0].y, b;
            b = der[1].x - der[1].y * k;
            g.drawLine((int) b, 0, (int) (k * height + b), height);
            return true;
        }
        double k = der[0].y / der[0].x, b;
        b = der[1].y - der[1].x * k;
        g.drawLine(0, (int) b, width, (int) (k * width + b));
        return true;
    }

    private void redrawWithColors(Color pointC, Color line, GL2 gl, int width, int height) {
        if (points.isEmpty())
            return;

        Point lastPoint = points.getFirst();
        Point pointNow;

        g.setColor(line);
        for (int i = 1; i < points.size(); i++) {
            pointNow = points.get(i);
            drawDottedLine(lastPoint.x, lastPoint.y, pointNow.x, pointNow.y, 100, g);
            lastPoint = pointNow;
        }

        g.setColor(pointC);
        for (Point point : points)
            g.fillOval(point.x - pointSize[0] / 2, point.y - pointSize[1] / 2, pointSize[0], pointSize[1]);
        g.setColor(Color.white);
        lastPoint = points.getLast();
        g.fillOval(lastPoint.x - pointSize[0] / 2 + 2, lastPoint.y - pointSize[1] / 2 + 2, pointSize[0] - 4, pointSize[1] - 4);
    }

    public void redrawLines(Graphics g, int w, int h) {
        redrawWithColors(pointColor, lineColor, g, w, h);
    }

    public Point getNearPoint(Point p0, int dist) {
        double d2 = dist * dist;

        for (Point point : points) {
            if ((point.x - p0.x) * (point.x - p0.x) + (point.y - p0.y) * (point.y - p0.y) <= d2)
                return point;
        }
        return null;
    }*/
}
