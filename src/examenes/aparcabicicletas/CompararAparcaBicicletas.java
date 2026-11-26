package examenes.aparcabicicletas;

import java.util.Comparator;

public class CompararAparcaBicicletas implements Comparator<AparcaBicicleta>{
    
    @Override
    public int compare(AparcaBicicleta a, AparcaBicicleta b) {
        return Integer.compare(a.getId(), b.getId());
    }
}
