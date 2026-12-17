package practice10;

public class Rotation2DOperator extends AbstractVectorOperator implements InvertibleOperator {
    private final double angleRadians;

    public Rotation2DOperator(String name, double angleDegrees) {
        super(name);
        this.angleRadians = Math.toRadians(angleDegrees);
    }

    @Override
    public Vec2D transform(Vec2D v) {
        double cos = Math.cos(angleRadians);
        double sin = Math.sin(angleRadians);
        return new Vec2D(v.x * cos - v.y * sin, v.x * sin + v.y * cos);
    }

    @Override
    public Vec2D inverseTransform(Vec2D v) {
        double cos = Math.cos(-angleRadians);
        double sin = Math.sin(-angleRadians);
        return new Vec2D(v.x * cos - v.y * sin, v.x * sin + v.y * cos);
    }
}
