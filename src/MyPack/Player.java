package MyPack;

public class Player extends GameObject {

    public Player(int x, int y) {
        super(x, y);
    }

    public void move(int nx, int ny) {
        setPosition(nx, ny);
    }
}
