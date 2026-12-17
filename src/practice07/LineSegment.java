package practice07;

public class LineSegment {
    private Point start;
    private Point end;

    public LineSegment(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public LineSegment(double x1, double y1, double x2, double y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    public double getLength() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return Math.hypot(dx, dy);
    }

    public Point getMidPoint() {
        double midX = (start.getX() + end.getX()) / 2.0;
        double midY = (start.getY() + end.getY()) / 2.0;
        return new Point(midX, midY);
    }

    public void printSegment() {
        System.out.println("Відрізок: (" + start.getX() + "; " + start.getY() + ") -> (" +
                end.getX() + "; " + end.getY() + ") | Довжина: " + getLength());
    }

    public Point getStart() {
        return start;
    }

    public Point getEnd() {
        return end;
    }
}
