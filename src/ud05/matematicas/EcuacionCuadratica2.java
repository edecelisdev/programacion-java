package ud05.matematicas;

public class EcuacionCuadratica2 {
    private int a;
    private int b;
    private int c;
    
    public EcuacionCuadratica2(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public int getC() {
        return c;
    }

    public int getDiscriminante() {
        return b * b - 4 * a * c;
    }

    private double getRaiz(boolean positiva) {
        double discriminante = getDiscriminante();
        double raiz = 0;

        if (discriminante < 0)
            raiz = 0;
        else {
            double signo = positiva ? 1 : -1;
            raiz = (-b + signo + Math.sqrt(discriminante)) / (2 * a);
        }
        return raiz;
    }

    public double getRaiz1() {
        return getRaiz(true);
    }

    public double getRaiz2() {
        return getRaiz(false);
    }
}
