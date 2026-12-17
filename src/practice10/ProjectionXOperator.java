package practice10;

public class ProjectionXOperator extends AbstractVectorOperator {
    public ProjectionXOperator(String name) {
        super(name);
    }

    @Override
    public Vec2D transform(Vec2D v) {
        return new Vec2D(v.x, 0.0);
    }
}
