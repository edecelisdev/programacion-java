package ud05.hospital;

public class Hospital {
    private static final int MAX_C = 200;
    private Paciente[] camas;
    private int libres;

    public Hospital() {
        camas = new Paciente[MAX_C];
        libres = MAX_C;
    }

    public int getLibres() {
        return libres;
    }

    public boolean hayLibres() {
        return libres > 0;
    }

    public int primeraLibre() {
        int pos = 0;
        for (int i = 1; i < MAX_C; i++) {
            if (camas[i] == null) {
                pos = i;
                break;
            }
        }
        return pos;
    }

    public boolean ingresarPaciente(Paciente p) {
        boolean ingreso = true;
        if (hayLibres()) {
            camas[primeraLibre()] = p;
            libres -= 1;
        } else
            ingreso = false;

        return ingreso;
    }

    private void altaPaciente(int i) {
        camas[i] = null;
        libres += 1;
    }

    public void darAltas() {
        for (int i = 0; i < MAX_C; i++) {
            if (camas[i] != null) {
                camas[i].mejorar();
                if (camas[i].getEstado() == 6)
                    altaPaciente(i);
            }

        }
    }

    @Override
    public String toString() {
        String informacion = "";

        for (int i = 1; i < MAX_C; i++) {
            if (camas[i] != null) {
                informacion += i + " " + camas[i].getNombre() + " " + camas[i].getEdad()
                + " " + camas[i].getEstado() + "\n";
            } else
                informacion += i + " libre\n";
        }
        return informacion;
    }

}
