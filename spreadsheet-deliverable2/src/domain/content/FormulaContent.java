package domain.content;

public class FormulaContent implements Content {
    private final String expression;

    public FormulaContent(String expression) {
        if (expression == null || !expression.startsWith("=")) {
            throw new IllegalArgumentException("Formula must start with '='");
        }
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }

    @Override
    public String getRawContent() {
        return expression;
    }
}