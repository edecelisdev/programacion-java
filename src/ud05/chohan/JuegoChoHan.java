package ud05.chohan;


import java.util.Scanner;

public class JuegoChoHan {
    private int dinero;

    

    public JuegoChoHan(int dinero) {
        this.dinero = dinero;
    }

    private boolean esNumero(String s) {
        if (s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }

    public void jugar() {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        final int numDados = 2;
        Cubilete cubilete = new Cubilete(numDados);

        while (dinero > 0) {
            String respuesta = "";
            int apuesta = 0;
            boolean repetir = true;

            while (repetir) {
                System.out.println("Tienes " + dinero + " euros. ¿Cuánto apuestas? (o SALIR)");
                respuesta = sc.nextLine();

                if (esNumero(respuesta)) {
                    apuesta = Integer.parseInt(respuesta);
                    if (apuesta > 0 && apuesta <= dinero)
                        repetir = false;
                } else if (respuesta.equalsIgnoreCase("SALIR")) {
                    salir = true;
                    repetir = false;
                }
                
                if (repetir) 
                    System.out.println("Apuesta incorrecta, vuelve a intentarlo.");
            }

            if (salir)
                break;

            System.out.println("El crupier hace girar el cubilete y se oye el traqueteo de los dados.");
            System.out.println("El crupier golpea el cubilete contra el suelo, todavía cubriendo los dados y pide tu apuesta.");
            
            cubilete.lanzar();

            System.out.println("¿CHO (par) o HAN (impar)?");
            String decision = sc.nextLine();

            System.out.println("El crupier levanta el cubilete para revelar:");

            System.out.println(cubilete);
            cubilete.dibujarDados();
            int suma = cubilete.getSuma();

            if (decision.equalsIgnoreCase("CHO") && suma % 2 == 0 
            || decision.equalsIgnoreCase("HAN") && suma % 2 == 1) {
                int tasas = apuesta * 10 / 100;
                dinero += apuesta - tasas;
                System.out.println("¡Has ganado! Tienes " + dinero + " euros");
                System.out.println("la casa se lleva " + tasas + " euros en tasas.");
            } else {
                dinero -= apuesta;
                System.out.println("¡Has perdido! Tienes " + dinero + " euros");
            }

        }
        sc.close();
    }

    public static void main(String[] args) {
        JuegoChoHan ch = new JuegoChoHan(5000);
        ch.jugar();
    }
}


