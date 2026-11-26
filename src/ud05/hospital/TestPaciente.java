package ud05.hospital;

public class TestPaciente {
    public static void main(String[] args) {
        Paciente ant = new Paciente("Antonio", 20);
        Paciente mig = new Paciente("Miguel", 30);
    
        System.out.println("Estado Antonio: " + ant.getEstado());
        System.out.println("Estado Miguel: " +mig.getEstado());

        int resultado = ant.compararCon(mig);
        System.out.println("Comparación: " + resultado);

        if (ant.getEstado() != mig.getEstado()) {
            for (int i = 0; i < 6; i++) {
                if (ant.getEstado() < mig.getEstado())
                    ant.mejorar();
                else
                    mig.mejorar();

                if (ant.getEstado() == mig.getEstado())
                    break;
            }
        }

        System.out.println("Nuevo estado Antonio: " + ant.getEstado());
        System.out.println("Nuevo estado Miguel: " + mig.getEstado());
    }
}
