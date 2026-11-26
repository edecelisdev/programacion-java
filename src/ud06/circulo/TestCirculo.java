package ud06.circulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestCirculo {
    public static void main(String[] args) {
        Circulo c1 = new Circulo(4.7);
        Circulo c2 = new Circulo(4.9);
        Circulo c3 = new Circulo(4.2);

        List<Circulo> lista = new ArrayList<>();

        lista.add(c1);
        lista.add(c2);
        lista.add(c3);

        System.out.println(lista);
        Collections.sort(lista);
        System.out.println(lista);
    }
}
