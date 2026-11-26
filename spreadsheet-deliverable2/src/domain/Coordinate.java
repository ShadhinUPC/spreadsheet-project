package domain;

import java.util.Objects;

public class Coordinate {
    private final String column; // e.g., "A", "B", "AA"
    private final int row;       // 1-based index

    public Coordinate(String column, int row) {
        if (column == null || !column.matches("[A-Za-z]+") || row < 1) {
            throw new IllegalArgumentException("Invalid coordinate: " + column + row);
        }
        this.column = column.toUpperCase();
        this.row = row;
    }

    public static Coordinate fromString(String ref) {
        if (ref == null || !ref.matches("[A-Za-z]+[1-9][0-9]*")) {
            throw new IllegalArgumentException("Invalid cell reference: " + ref);
        }
        String colPart = ref.replaceAll("[0-9]", "");
        int rowPart = Integer.parseInt(ref.replaceAll("[A-Za-z]", ""));
        return new Coordinate(colPart, rowPart);
    }

    public String getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    // Converts "A" -> 1, "Z" -> 26, "AA" -> 27
    public int getColumnIndex() {
        int result = 0;
        for (int i = 0; i < column.length(); i++) {
            result = result * 26 + (column.charAt(i) - 'A' + 1);
        }
        return result;
    }

    // Converts 1 -> "A", 26 -> "Z", 27 -> "AA"
    public static String indexToColumn(int index) {
        StringBuilder sb = new StringBuilder();
        while (index > 0) {
            int rem = (index - 1) % 26;
            sb.insert(0, (char) ('A' + rem));
            index = (index - 1) / 26;
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return column + row;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinate that)) return false;
        return row == that.row && column.equals(that.column);
    }

    @Override
    public int hashCode() {
        return Objects.hash(column, row);
    }
}