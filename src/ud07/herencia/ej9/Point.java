package ud07.herencia.ej9;

public class Point {
    private float x;
    private float y;
    
    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Point() {
        x = 0.0F;
        y = 0.0F;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setXY(float x, float y) {
        setX(x);
        setY(y);
    }

    public float[] getXY() {
        float[] res = {x, y};
        return res;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    
}
