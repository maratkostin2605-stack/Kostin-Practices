package practice09;

import java.util.Locale;

public class Polyline {
    private final Point2D[] vertices;
    private int count;

    public Polyline(int maxVertices) {
        this.vertices = new Point2D[Math.max(2, maxVertices)];
        this.count = 0;
    }

    public void addVertex(double x, double y) {
        if (count >= vertices.length) {
            return;
        }
        vertices[count++] = new Point2D(x, y);
    }

    public double getTotalLength() {
        if (count < 2) {
            return 0.0;
        }
        double total = 0.0;
        for (int i = 0; i < count - 1; i++) {
            total += vertices[i].distanceTo(vertices[i + 1]);
        }
        return total;
    }

    public double getClosedPerimeter() {
        if (count < 2) {
            return 0.0;
        }
        double perimeter = getTotalLength();
        if (count >= 3) {
            perimeter += vertices[count - 1].distanceTo(vertices[0]);
        }
        return perimeter;
    }

    public int getVertexCount() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Polyline{vertices=[");
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(vertices[i]);
        }
        sb.append(String.format(Locale.US, "], length=%.2f, closedPerimeter=%.2f}",
                getTotalLength(), getClosedPerimeter()));
        return sb.toString();
    }
}
