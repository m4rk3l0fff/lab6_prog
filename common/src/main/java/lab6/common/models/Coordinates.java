package lab6.common.models;

import java.io.Serializable;

public class Coordinates implements Serializable {
    private static final long serialVersionUID = 1L;

    private long x;
    private int y;

    public Coordinates(long x, int y) {
        this.x = x;
        this.y = y;
    }

    public long getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() { return x + ";" + y; }
}
