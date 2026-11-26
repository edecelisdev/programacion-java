package ud05.chohan;

import java.util.Random;

public class Dado {
    private int valor;
    private static Random random = new Random();

    public Dado() {
        valor = 1;
    }

    public int lanzar() {
        valor = random.nextInt(6) + 1;
        return valor;
    }

    public int getValor() {
        return valor;
    }

    public String getNombreJapones() {
        String nombre = "";

        switch (valor) {
            case 1: nombre = "ICHI"; break;
            case 2: nombre = "NI"; break;
            case 3: nombre = "SAN"; break;
            case 4: nombre = "SHI"; break;
            case 5: nombre = "GO"; break;
            case 6: nombre = "ROKU"; break;
        }

        return nombre;
    }

    

    @Override
    public String toString() {
        return getNombreJapones() + "(" + valor + ")";
    }

    public String[] getDibujo() {
        String[] dibujo;

        switch (valor) {
            case 1:
                dibujo = new String[]{
                    "+-------+",
                    "|       |",
                    "|   O   |",
                    "|       |",
                    "+-------+"
                };
                break;
            case 2:
                dibujo = new String[]{
                    "+-------+",
                    "| O     |",
                    "|       |",
                    "|     O |",
                    "+-------+"
                };
                break;
            case 3:
                dibujo = new String[]{
                    "+-------+",
                    "| O     |",
                    "|   O   |",
                    "|     O |",
                    "+-------+"
                };
                break;
            case 4:
                dibujo = new String[]{
                    "+-------+",
                    "| O   O |",
                    "|       |",
                    "| O   O |",
                    "+-------+"
                };
                break;
            case 5:
                dibujo = new String[]{
                    "+-------+",
                    "| O   O |",
                    "|   O   |",
                    "| O   O |",
                    "+-------+"
                };
                break;
            case 6:
                dibujo = new String[]{
                    "+-------+",
                    "| O   O |",
                    "| O   O |",
                    "| O   O |",
                    "+-------+"
                };
                break;
            default:
                dibujo = new String[0];
        }

        return dibujo;
    }
}


