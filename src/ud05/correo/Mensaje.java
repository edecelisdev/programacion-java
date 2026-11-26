package ud05.correo;

public class Mensaje {
    private int codigo;
    private String emisor;
    private String destinatario;
    private String asunto;
    private String texto;
    private static int contador = 1;


    public Mensaje(String emisor, String destinatario, String asunto, String texto) {
        this.emisor = emisor;
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.texto = texto;
        codigo = contador;
        contador++;
    }


    
    public int getCodigo() {
        return codigo;
    }



    public String getEmisor() {
        return emisor;
    }



    public String getDestinatario() {
        return destinatario;
    }



    public String getAsunto() {
        return asunto;
    }



    public String getTexto() {
        return texto;
    }



    @Override
    public boolean equals(Object obj) {
        boolean equals = true;
        if (this == obj)
            equals = true;
        if (obj == null)
            equals = false;
        if (getClass() != obj.getClass())
            equals = false;
        Mensaje other = (Mensaje) obj;
        if (codigo != other.codigo)
            equals = false;
        return equals;
    }

    public static boolean validar(String email) {
        boolean veredicto = false;
        int arroba = email.indexOf("@");
        int punto = email.lastIndexOf(".");
        if (arroba != -1 && punto != -1 && arroba < punto)
            veredicto = true;

        return veredicto;
    }



    @Override
    public String toString() {
        return "\nMensaje " + codigo + "\nEmisor: " + emisor + "\nDestinatario: " + destinatario + "\nAsunto: "
                + asunto + "\nTexto: " + texto;
    }

    
}
