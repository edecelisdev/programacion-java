package ud05.vehiculo;

public class Motocicleta {
    private int caballos;
    private int velocidadMaxima;
    private String matricula;
    
    public Motocicleta(int caballos, int velocidadMaxima, String matricula) {
        this.caballos = caballos;
        this.velocidadMaxima = velocidadMaxima;
        this.matricula = matricula;
    }

    public Motocicleta(String matricula) {
        this(15, 120, matricula);
    }

    public int getCaballos() {
        return caballos;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setCaballos(int caballos) {
        this.caballos = caballos;
    }

    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public static boolean esMatriculaValida(String matricula) {
        boolean respuesta = true;

        final int longDig = 4;
        final int longMat = 7;
        String noValido = "AEIOUQÑ";

        if (matricula.length() != longMat)
            respuesta = false;
        else {
            for (int i = 0; i < longDig; i++) {
                char c = matricula.charAt(i);

                if (c < '0' && c > '9') {
                    respuesta = false;
                    break;  
                }
            
            }

            for (int i = longDig; i < longMat; i++) {
                char c = matricula.charAt(i);

                if (c < 'A' && c > 'Z' || noValido.indexOf(c) != -1) {
                    respuesta = false;
                    break;
                }
            }
        }
        

        return respuesta;
    }

    @Override
    public String toString() {
        return "Motocicleta [caballos=" + caballos + ", velocidad máxima=" + velocidadMaxima + ", matrícula=" + matricula
                + "]";
    }

    
}
