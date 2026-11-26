package ud07.interfaces.movable;

public class TestMovable {
    public static void main(String[] args) {
        MovablePoint p1 = new MovablePoint(1, 2);
        System.out.println(p1);
        // (1,2)
        p1.moveDown();
        System.out.println(p1);
        // (1,3)
        p1.moveRight();
        System.out.println(p1);
        // (2,3)

        // Test Polymorphism
        Movable p2 = new MovablePoint(3, 4);    // Upcast
        p2.moveUp();
        System.out.println(p2);
        // (3,3)

        MovablePoint p3 = (MovablePoint) p2;    // Downcast
        System.out.println(p3);
        // (3,3)

    }
}
