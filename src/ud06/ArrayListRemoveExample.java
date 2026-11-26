package ud06;

import java.util.ArrayList;
import java.util.List;

public class ArrayListRemoveExample {
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>();

        lista.add("Juan");
        lista.add("Pedro");
        lista.add("José");
        lista.add("María");
        lista.add("Sofía");

        System.out.println(lista);
        
        lista.remove("Juan");
        lista.remove("María");

        System.out.println(lista);
        
        lista.remove(1);

        System.out.println(lista);
    }
}
