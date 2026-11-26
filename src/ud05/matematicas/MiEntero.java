package ud05.matematicas;

public class MiEntero {
    private int valor;

    public MiEntero(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    
    public static boolean esPar(int valor) {
        return valor % 2 == 0;
    }

    public static boolean esImpar(int valor) {
        return !esPar(valor);
    }

    public static boolean esPrimo(int valor) {
        boolean r = true;
        if (valor <= 1)
            r = false;

        for (int i = 2; i * i <= valor; i++) {
            if (valor % i == 0) {
                r = false;
                break;
            }     
        }
        return r;
    }

    public boolean esPar() {
        return esPar(valor);
    }

    public boolean esImpar() {
        return esImpar(valor);
    }

    public boolean esPrimo() {
        return esPrimo(valor);
    }


    public static boolean esPar(MiEntero x) {
        return esPar(x.valor);
    }

    public static boolean esImpar(MiEntero x) {
        return esImpar(x.valor);
    }

    public static boolean esPrimo(MiEntero x) {
        return esPrimo(x.valor);
    }

    public boolean equals(int valor) {
        return valor == this.valor;
    }

    public boolean equals(MiEntero x) {
        return x.valor == valor;
    }
}
