import java.awt.*;
import com.jogamp.opengl.GL2;


public class Point3D {
    double x, y, z;

    public Point3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point3D() {
        x = 0;
        y = 0;
        z = 0;
    }


    public static Point3D multiply(Point3D point, double k){
        return new Point3D(point.x * k, point.y * k, point.z * k);
    }

    public static Point3D add(Point3D a, Point3D b) {
        return new Point3D(a.x + b.x, a.y + b.y, a.z + b.z);
    }

    public Point3D negative() { return new Point3D(-x, -y, -z); }

    public static Point3D division(Point3D a, Point3D b) { return Point3D.add(a, b.negative()); }

    public Point3D copy() { return new Point3D(x, y, z); }

    public void glVertex(GL2 gl) {
        gl.glVertex3d(x, y, z);
    }

    public double normaRect() {
        return x * x + y * y + z * z;
    }

    @Override
    public String toString() {
        return "Point3D(" + x + ", " + y + ", " + z + ")";
    }
}
