package practice10;

public class ProgressBarWidget extends UiWidget {
    private final int progressPercent;

    public ProgressBarWidget(String id, int width, int height, int progressPercent) {
        super(id, width, height);
        this.progressPercent = Math.max(0, Math.min(100, progressPercent));
    }

    @Override
    public String renderHtml() {
        return String.format("<progress id=\"%s\" value=\"%d\" max=\"100\" style=\"width:%dpx;height:%dpx;\"></progress>",
                id, progressPercent, width, height);
    }
}
