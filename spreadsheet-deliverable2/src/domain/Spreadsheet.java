package domain;

import domain.content.Content;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Spreadsheet {
    private final Map<Coordinate, Cell> cells = new HashMap<>();

    public void setCellContent(Coordinate coord, Content content) {
        if (content == null || content.getRawContent().isEmpty()) {
            cells.remove(coord);
        } else {
            cells.put(coord, new Cell(coord, content));
        }
    }

    public Content getCellContent(Coordinate coord) {
        Cell cell = cells.get(coord);
        return (cell != null) ? cell.getContent() : null;
    }

    public Map<Coordinate, Cell> getAllCells() {
        return Collections.unmodifiableMap(cells);
    }

    public int getMaxRow() {
        return cells.keySet().stream().mapToInt(Coordinate::getRow).max().orElse(0);
    }

    public int getMaxColumnIndex() {
        return cells.keySet().stream().mapToInt(Coordinate::getColumnIndex).max().orElse(0);
    }
}