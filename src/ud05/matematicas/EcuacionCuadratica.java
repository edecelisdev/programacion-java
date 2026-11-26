package ud05.matematicas;

public class EcuacionCuadratica {
    private int a;
    private int b;
    private int c;
    
    public EcuacionCuadratica(int a, int b, int c) {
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

    public double getRaiz1() {
        double respuesta = 0;
        int discriminante = getDiscriminante();
        if (discriminante >= 0)
            respuesta = (-b + Math.sqrt(discriminante)) / (2 * a);
        return respuesta;
    }

    public double getRaiz2() {
        double respuesta = 0;
        int discriminante = getDiscriminante();
        if (discriminante >= 0)
            respuesta = (-b - Math.sqrt(discriminante)) / (2 * a);
        return respuesta;
    }
}
