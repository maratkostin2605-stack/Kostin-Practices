package practice10;

public class TextInputWidget extends UiWidget {
    private final String placeholder;

    public TextInputWidget(String id, int width, int height, String placeholder) {
        super(id, width, height);
        this.placeholder = (placeholder == null) ? "" : placeholder;
    }

    @Override
    public String renderHtml() {
        return String.format("<input id=\"%s\" placeholder=\"%s\" style=\"width:%dpx;height:%dpx;\"/>",
                id, placeholder, width, height);
    }
}
