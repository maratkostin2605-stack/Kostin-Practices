package practice10;

public abstract class UiWidget {
    protected String id;
    protected int width;
    protected int height;

    public UiWidget(String id, int width, int height) {
        this.id = (id == null || id.isBlank()) ? "widget" : id.trim();
        this.width = Math.max(1, width);
        this.height = Math.max(1, height);
    }

    public abstract String renderHtml();
}
