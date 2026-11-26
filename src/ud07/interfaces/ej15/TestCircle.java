package ud07.interfaces.ej15;

public class TestCircle {
    public static void main(String[] args) {
        GeometricObject g1 = new Circle(3);

        System.out.println("Área del círculo: " + g1.getArea());
        System.out.println("Perímetro del círculo: " + g1.getPerimeter());

        Circle c1 = (Circle) g1;

        System.out.println("Área del círculo casteado: " + c1.getArea());
        System.out.println("Perímetro del círculo casteado: " + c1.getPerimeter());
    }
}
