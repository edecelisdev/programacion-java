package ud07.polimorfismo;

public class TestMonster {
    public static void main(String[] args) {
        Monster m1 = new FireMonster("r2u2");
        Monster m2 = new WaterMonster("v2r2");
        Monster m3 = new StoneMonster("r2r2");

        // Invoke the actual implementation
        System.out.println(m1.attack());
        System.out.println(m2.attack());
        System.out.println(m3.attack());

        m1 = new StoneMonster("a2b2");
        System.out.println(m1.attack());

        /* No se puede crear un monstruo sin saber su tipo
        Monster m4 = new Monster("v2u2");
        System.out.println(m4);
        */

    }

}
