package ud04.arrays;

public class Punto {
    private int x;
    private int y;
    private static final Punto ORIGEN = new Punto(0, 0); // Punto constante para el origen

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public double distancia(Punto otro) {
        int dx = this.x - otro.x;
        int dy = this.y - otro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double distanciaOrigen() {
        return distancia(ORIGEN);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
