package practice10;

public abstract class AbstractVectorOperator {
    private final String name;

    public AbstractVectorOperator(String name) {
        this.name = (name == null || name.isBlank()) ? "Оператор" : name.trim();
    }

    public abstract Vec2D transform(Vec2D v);

    public String getName() {
        return name;
    }
}
