import com.jogamp.opengl.GL2;


public class Color {
    public float r, g, b;

    public static final Color BLACK = new Color(0f, 0f, 0f);
    public static final Color WHITE = new Color(1f, 1f, 1f);
    public static final Color RED = new Color(1f, 0f, 0f);
    public static final Color GREEN = new Color(0f, 1f, 0f);
    public static final Color BLUE = new Color(0f, 0f, 1f);


    public Color(float r, float g, float b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public void glSetThisColor(GL2 gl) {
        gl.glColor3f(r, g, b);
    }

    public Color add(Color point) {
        return new Color(r + point.r, g + point.g, b + point.b);
    }

    public Color multiply(float k) {
        return new Color(r * k, g * k, b * k);
    }
}
