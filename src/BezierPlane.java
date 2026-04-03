import com.jogamp.opengl.GL2;

import java.util.ArrayList;
import java.util.List;


public class BezierPlane {
    List<BezierLine> lines;
    int countPoints = 20;
    Color color = Color.GREEN, pointsColor = Color.RED;
    Point3D[][] planePoints = null;

    public BezierPlane(BezierLine line) {
        lines = new ArrayList<>();
        lines.add(line);
    }

    public BezierPlane(List<BezierLine> lines) {
        this.lines = lines;
    }

    public Point3D[][] evaluatePoints1(int count) {
        planePoints = new Point3D[lines.size()][count];
        BezierLine line;
        for (int i = 0; i < lines.size(); i++) {
            line = lines.get(i);
            planePoints[i] = line.BezierPoints(line.points, count);
        }
        return planePoints;
    }

    public Point3D[][] evaluatePoints2(int count1, int count2) {
        Point3D[][] fPoints = evaluatePoints1(count1);
        Point3D[][] res = new Point3D[count1][count2];
        BezierLine line;
        for (int i = 0; i < count1; i++) {
            line = new BezierLine(fPoints[0][i]);
            for (int j = 1; j < fPoints.length; j++)
                line.points.add(fPoints[j][i]);
            res[i] = line.BezierPoints(line.points, count2);
        }
        planePoints = res;
        return planePoints;
    }

    public void drawPlane(GL2 gl) {
        if (planePoints == null) return;
        color.glSetThisColor(gl);
        gl.glBegin(gl.GL_TRIANGLES);
        Point3D polyMPoint;
        double d;
        for (int i = 0; i < planePoints.length - 1; i++) {
            for (int j = 0; j < planePoints[0].length - 1; j++) {
                /*polyMPoint = Point3D.multiply(Point3D.add(Point3D.add(planePoints[i][j], planePoints[i][j + 1]), planePoints[i + 1][j]), 1. / 3);
                polyMPoint.z -= 3;
                d = polyMPoint.normaRect();
                d = 1 * (d);
                if (d > 1) d = 1;
                if (d < 0.02) d = 0.02;*/
                float v2 = i % 2 == 1 && j % 2 == 1 ? 0.4f : 0;
                //gl.glColor3f(0, 1, 0);
                //gl.glColor3f((1 - (i % 2)) * (j % 2 == 0 ? 0.9f : 1) + v2 , (i % 2) * 0.9f, v2);
                gl.glColor3f(1 - (i % 2) , i % 2, 0);

                planePoints[i][j].glVertex(gl);
                planePoints[i][j + 1].glVertex(gl);
                planePoints[i + 1][j + 1 - (i + j) % 2].glVertex(gl);
                //planePoints[i + 1][j].glVertex(gl);

                float v = i % 2 == 1 && j % 2 == 1 ? 0.2f : 0;
                //gl.glColor3f(i % 2, (1 - (i % 2)) * (j % 2 == 0 ? 0.8f : 0.9f) + v, v);
                gl.glColor3f(i % 2, 1 - (i % 2), 0);
                planePoints[i][j + (i + j) % 2].glVertex(gl);
                //gl.glColor3f(1, 0, 0);
                //planePoints[i][j + 1].glVertex(gl);
                planePoints[i + 1][j + 1].glVertex(gl);
                planePoints[i + 1][j].glVertex(gl);
            }
        }
        gl.glEnd();
    }
}
