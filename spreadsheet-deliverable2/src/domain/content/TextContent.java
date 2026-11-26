package domain.content;

public class TextContent implements Content {
    private final String text;

    public TextContent(String text) {
        this.text = text == null ? "" : text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String getRawContent() {
        return text;
    }
}