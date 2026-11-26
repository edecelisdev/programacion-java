package ud07.interfaces.movable;

public class MovablePoint implements Movable {
    private int x;
    private int y;
    
    public MovablePoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    @Override
    public void moveDown() {
        y++;
        
    }

    @Override
    public void moveLeft() {
        x--;
        
    }

    @Override
    public void moveRight() {
        x++;
        
    }

    @Override
    public void moveUp() {
        y--;
        
    }

    
}
