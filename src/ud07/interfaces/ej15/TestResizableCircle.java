package ud07.interfaces.ej15;

public class TestResizableCircle {

    public static void main(String[] args) {
        Circle c1 = new ResizableCircle(3);

        System.out.println("Área del círculo: " + c1.getArea());
        System.out.println("Perímetro del círculo: " + c1.getPerimeter());

        Resizable r1 = (Resizable) c1;
        r1.resize(10);

        c1 = (ResizableCircle) r1;

        System.out.println("Área del círculo modificado: " + c1.getArea());
        System.out.println("Perímetro del círculo modificado: " + c1.getPerimeter());

    }
}
