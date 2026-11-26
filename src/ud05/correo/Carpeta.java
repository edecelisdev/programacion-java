package ud05.correo;

public class Carpeta {
    private String nombre;
    private Mensaje[] mensajes;
    private static final int CAP = 100;
    private int numMensajes;

    public Carpeta(String nombre) {
        this.nombre = nombre;
        mensajes = new Mensaje[CAP];
        numMensajes = 0;
    }

    public boolean aniadir(Mensaje m) {
        boolean aniadir = true;
        if (numMensajes < CAP) {
            for (int i = 0; i < numMensajes; i++) {
                if (mensajes[i].equals(m)) {
                    aniadir = false;
                    break;
                }
            }
        } else 
            aniadir = false;

        if (aniadir) {
            mensajes[numMensajes] = m;
            numMensajes++;
        }

        return aniadir;
    }

    public boolean borrar(Mensaje m) {
        boolean borrar = false;
        for (int i = 0; i < numMensajes; i++) {
            if (mensajes[i].equals(m)) {
                for (int j = i; j < numMensajes; j++)
                    mensajes[j] = mensajes[j + 1];

                numMensajes--;
                mensajes[numMensajes] = null;
                borrar = true;
            }
        }
        return borrar;
    }

    public Mensaje buscar(int codigo) {
        Mensaje resultado = null;

        for (int i = 0; i < numMensajes; i++) {
            if (mensajes[i].getCodigo() == codigo) {
                resultado = mensajes[i];
                break;
            }
        }

        return resultado;
    }

    @Override
    public String toString() {
        String carpeta = "Nombre: " + nombre + "\n";
        for (int i = 0; i < numMensajes; i++) {
            carpeta += mensajes[i];
        }
        return carpeta;
    }

    public static boolean moverMensaje(Carpeta origen, Carpeta destino, int codigo) {
        boolean posible = false;

        Mensaje deOrigen = origen.buscar(codigo);
        if (deOrigen != null) {
            boolean aniadido = destino.aniadir(deOrigen);
            if (aniadido) {
                origen.borrar(deOrigen);
                posible = true;
            }
        }
        return posible;
    }

}
