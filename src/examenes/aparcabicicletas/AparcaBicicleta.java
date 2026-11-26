package examenes.aparcabicicletas;

public class AparcaBicicleta {
    private int id;
    private double x;
    private double y;
    private String barrio;
    private int aros;
    private boolean instalado;
    
    public AparcaBicicleta(int id, double x, double y, String barrio, int aros, boolean instalado) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.barrio = barrio;
        this.aros = aros;
        this.instalado = instalado;
    }

    public AparcaBicicleta(int id, double x, double y, String barrio) {
        this(id, x, y, barrio, 0, false);
    }

    public int getId() {
        return id;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String getBarrio() {
        return barrio;
    }

    public int getAros() {
        return aros;
    }

    public boolean isInstalado() {
        return instalado;
    }

    @Override
    public String toString() {
        String res = String.format("AparcaBicicleta id: %d\n    coordenadaX: %.15f\n    coordenadaY: %.15f\n    aros: %d\n    Instalado: " + (instalado ? "SI" : "NO"), 
            id, x, y, aros);

        return res;
    }
    
}
