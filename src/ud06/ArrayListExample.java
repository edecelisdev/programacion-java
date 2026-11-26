package ud06;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>();

        lista.add("Juan");
        lista.add("Pedro");
        lista.add("José");
        lista.add("María");
        lista.add("Sofía");

        System.out.println(lista);
        lista.add(3, "Carlos");
        System.out.println(lista);
    }
}
