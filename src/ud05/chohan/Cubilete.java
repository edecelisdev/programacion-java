package ud05.chohan;

public class Cubilete {
    private Dado[] dados;

    public Cubilete(int cant) {
        dados = new Dado[cant];
        for (int i = 0; i < dados.length; i++)
            dados[i] = new Dado();
    }

    public void lanzar() {
        for (Dado dado : dados) {
            dado.lanzar();
        }
    }
    
    public int getSuma() {
        int suma = 0;
        for (Dado dado : dados) {
            suma += dado.getValor();
        }
        return suma;
    }

    public Dado[] getDados() {
        return dados;
    }

    @Override
    public String toString() {
        String cadena = "";
        for (Dado dado : dados) {
            cadena += dado + " ";
        }
        return cadena;
    }

    public void dibujarDados() {
        final int longitud = 5;
        for (int i = 0; i < longitud; i++) {

            for (int j = 0; j < dados.length; j++) {
                System.out.print(dados[j].getDibujo()[i] + " ");
            }
            System.out.println();
        }

    }
}

