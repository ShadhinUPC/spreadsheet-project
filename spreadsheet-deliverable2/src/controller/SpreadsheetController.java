package controller;

import domain.Coordinate;
import domain.Spreadsheet;
import domain.content.*;
        import persistence.S2VSerializer;

import java.io.IOException;

public class SpreadsheetController {
    private Spreadsheet spreadsheet = new Spreadsheet();
    private final S2VSerializer serializer = new S2VSerializer();

    public void setCell(String coordStr, String input) {
        Coordinate coord = Coordinate.fromString(coordStr);
        if (input == null || input.isEmpty()) {
            spreadsheet.setCellContent(coord, null);
        } else if (input.startsWith("=")) {
            spreadsheet.setCellContent(coord, new FormulaContent(input));
        } else {
            try {
                double val = Double.parseDouble(input);
                spreadsheet.setCellContent(coord, new NumericalContent(val));
            } catch (NumberFormatException e) {
                spreadsheet.setCellContent(coord, new TextContent(input));
            }
        }
    }

    public String getCellContentString(String coordStr) {
        Coordinate coord = Coordinate.fromString(coordStr);
        Content content = spreadsheet.getCellContent(coord);
        if (content == null) return "[EMPTY]";
        return content.getRawContent() + " (" + content.getClass().getSimpleName() + ")";
    }

    public void saveSpreadsheet(String path) throws IOException {
        serializer.save(spreadsheet, path);
    }

    public void loadSpreadsheet(String path) throws IOException {
        this.spreadsheet = serializer.load(path);
    }
}


