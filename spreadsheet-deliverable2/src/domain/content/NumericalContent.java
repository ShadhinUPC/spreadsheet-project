package domain.content;

public class NumericalContent implements Content {
    private final double value;

    public NumericalContent(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String getRawContent() {
        // Format cleanly without ".0" if it's a whole number
        if (value == (long) value) {
            return String.format("%d", (long) value);
        }
        return String.valueOf(value);
    }
}