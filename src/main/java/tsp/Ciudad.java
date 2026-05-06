package tsp;

public class Ciudad {
    private final double x;
    private final double y;

    public Ciudad(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanciaA(Ciudad otra) {
        double dx = this.x - otra.x;
        double dy = this.y - otra.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() { return x; }
    public double getY() { return y; }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
