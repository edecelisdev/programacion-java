package ud07.interfaces.ej14;

public class MovableRectangle implements Movable {
    private MovablePoint esquina1;
    private MovablePoint esquina2;
    
    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
        esquina1 = new MovablePoint(x1, y1, xSpeed, ySpeed);
        esquina2 = new MovablePoint(x2, y2, xSpeed, ySpeed);
    }

    @Override
    public void moveDown() {
        esquina1.moveDown();
        esquina2.moveDown();
    }

    @Override
    public void moveLeft() {
        esquina1.moveLeft();
        esquina2.moveLeft();
    }

    @Override
    public void moveRight() {
        esquina1.moveRight();
        esquina2.moveRight();
    }

    @Override
    public void moveUp() {
        esquina1.moveUp();
        esquina2.moveUp();
    }

    @Override
    public String toString() {
        return "MovableRectangle [esquina1=" + esquina1 + ", esquina2=" + esquina2 + "]";
    }

    
}
