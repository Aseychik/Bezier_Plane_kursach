import com.jogamp.opengl.GL;
import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLEventListener;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.glu.GLU;

public class JavaRenderer implements GLEventListener {
    private float angleX = 0.0f;
    private float angleY = 0.0f;
    private float angleZ = 0.0f;
    private float zoom = 1.0f;
    private static final GLU glu = new GLU();
    BezierPlane bezierPlane, bezierPlane2;

    public JavaRenderer() {
        /*bezierPlane = new BezierPlane(new BezierLine(new Point3D(-1, -1, -1)));
        BezierLine l = bezierPlane.lines.get(0);
        l.points.add(new Point3D(-1, 0, 1));
        l.points.add(new Point3D(-1, 1, -0.7));

        l = new BezierLine(new Point3D(0, -0.7, -0.8));
        l.points.add(new Point3D(0, 0.2, 0.2));
        l.points.add(new Point3D(0, 0.7, -0.8));
        //l.points.add(new Point3D(0.5, 1.2, 1.4));

        bezierPlane.lines.add(l);

        l = new BezierLine(new Point3D(1, -1, -1));
        l.points.add(new Point3D(1, 0, 1));
        l.points.add(new Point3D(1, 1, -0.9));
        bezierPlane.lines.add(l);

        bezierPlane.evaluatePoints2(20, 20);*/
        double a = 9. / 16, b = 1, c = 3. / 4;
        bezierPlane = new BezierPlane(new BezierLine(new Point3D(0, 0, -a)));
        BezierLine l = new BezierLine(new Point3D(0, c, -a));
        l.points.add(new Point3D(b, c, -a));
        l.points.add(new Point3D(b, -c, -a));
        l.points.add(new Point3D(0, -c, -a));

        bezierPlane.lines.add(l);

        l = new BezierLine(new Point3D(0, c, 0));
        l.points.add(new Point3D(b, c, 0));
        l.points.add(new Point3D(b, -c, 0));
        l.points.add(new Point3D(0, -c, 0));

        //bezierPlane.lines.add(l);

        l = new BezierLine(new Point3D(0, c, a));
        l.points.add(new Point3D(b, c, a));
        l.points.add(new Point3D(b, -c, a));
        l.points.add(new Point3D(0, -c, a));

        bezierPlane.lines.add(l);

        bezierPlane.lines.add(new BezierLine(new Point3D(0, 0, a)));


        bezierPlane.evaluatePoints2(20, 20);

        bezierPlane2 = bezierPlane;

        bezierPlane = new BezierPlane(new BezierLine(new Point3D(0, 0, -a)));
        l = new BezierLine(new Point3D(0, c, -a));
        l.points.add(new Point3D(-b, c, -a));
        l.points.add(new Point3D(-b, -c, -a));
        l.points.add(new Point3D(0, -c, -a));

        bezierPlane.lines.add(l);

        l = new BezierLine(new Point3D(0, c, 0));
        l.points.add(new Point3D(-b, c, 0));
        l.points.add(new Point3D(-b, -c, 0));
        l.points.add(new Point3D(0, -c, 0));

        //bezierPlane.lines.add(l);

        l = new BezierLine(new Point3D(0, c, a));
        l.points.add(new Point3D(-b, c, a));
        l.points.add(new Point3D(-b, -c, a));
        l.points.add(new Point3D(0, -c, a));

        bezierPlane.lines.add(l);

        bezierPlane.lines.add(new BezierLine(new Point3D(0, 0, a)));


        bezierPlane.evaluatePoints2(20, 20);
    }

    public void display(GLAutoDrawable gLDrawable) {
        final GL2 gl = gLDrawable.getGL().getGL2();
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);
        gl.glClear(GL.GL_DEPTH_BUFFER_BIT);
        gl.glLoadIdentity();
        gl.glTranslatef(0.0f, 0.0f, -5.0f);


        if (Main.wireFrame)
            gl.glPolygonMode(gl.GL_FRONT_AND_BACK, gl.GL_LINE);
        else
            gl.glPolygonMode(gl.GL_FRONT_AND_BACK, gl.GL_FILL);

        angleX += Main.rotationX;
        angleY += Main.rotationY;
        angleZ += Main.rotationZ;
        zoom *= Main.zoomChange;
        gl.glRotatef(angleX, 1.0f, 0.0f, 0.0f);
        gl.glRotatef(angleY, 0.0f, 1.0f, 0.0f);
        gl.glRotatef(angleZ, 0.0f, 0.0f, 1.0f);
        gl.glScalef(zoom, zoom, zoom);

       /*BezierLine bezierLine = new BezierLine(new Point3D(-1, -1, -1));
       bezierLine.points.add(new Point3D(0.5, 0, 1));
       bezierLine.points.add(new Point3D(0, 0.5, -1));
       bezierLine.points.add(new Point3D(1, 1, -1));

       bezierLine.drawBezierPoints(20, gl);*/
        bezierPlane.drawPlane(gl);
        bezierPlane2.drawPlane(gl);
    }

    public void init(GLAutoDrawable gLDrawable) {
        final GL2 gl = gLDrawable.getGL().getGL2();
        gl.glShadeModel(GL2.GL_SMOOTH);
        gl.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        gl.glClearDepth(1.0f);
        gl.glEnable(GL.GL_DEPTH_TEST);
        gl.glDepthFunc(GL.GL_LEQUAL);
        gl.glHint(GL2.GL_PERSPECTIVE_CORRECTION_HINT, GL.GL_NICEST);
    }

    public void reshape(GLAutoDrawable gLDrawable, int x,
                        int y, int width, int height) {
        final GL2 gl = gLDrawable.getGL().getGL2();
        if (height <= 0) {
            height = 1;
        }
        final float h = (float) width / (float) height;
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();
        glu.gluPerspective(50.0f, h, 1.0, 1000.0);
        gl.glMatrixMode(GL2.GL_MODELVIEW);
        gl.glLoadIdentity();
    }

    public void dispose(GLAutoDrawable arg0) {

    }

}