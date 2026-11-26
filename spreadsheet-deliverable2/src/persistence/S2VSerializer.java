package persistence;

import domain.Coordinate;
import domain.Spreadsheet;
import domain.content.*;

        import java.io.*;
        import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class S2VSerializer {

    public void save(Spreadsheet spreadsheet, String filePath) throws IOException {
        int maxRow = spreadsheet.getMaxRow();
        List<String> lines = new ArrayList<>();

        for (int r = 1; r <= maxRow; r++) {
            // Find the last non-empty column in this specific row
            int lastColInRow = 0;
            for (Coordinate coord : spreadsheet.getAllCells().keySet()) {
                if (coord.getRow() == r && coord.getColumnIndex() > lastColInRow) {
                    lastColInRow = coord.getColumnIndex();
                }
            }

            if (lastColInRow == 0) {
                lines.add(""); // Completely empty row
                continue;
            }

            StringBuilder rowBuilder = new StringBuilder();
            for (int c = 1; c <= lastColInRow; c++) {
                Coordinate coord = new Coordinate(Coordinate.indexToColumn(c), r);
                Content content = spreadsheet.getCellContent(coord);

                if (content != null) {
                    String raw = content.getRawContent();
                    // S2V rule: replace ';' with ',' inside formulas when saving
                    if (content instanceof FormulaContent) {
                        raw = raw.replace(';', ',');
                    }
                    rowBuilder.append(raw);
                }

                if (c < lastColInRow) {
                    rowBuilder.append(";");
                }
            }
            lines.add(rowBuilder.toString());
        }

        Files.write(Path.of(filePath), lines);
    }

    public Spreadsheet load(String filePath) throws IOException {
        Spreadsheet spreadsheet = new Spreadsheet();
        List<String> lines = Files.readAllLines(Path.of(filePath));

        for (int r = 0; r < lines.size(); r++) {
            String line = lines.get(r);
            if (line.isEmpty()) continue;

            // -1 keeps trailing empty strings if any exist before the last semicolon
            String[] tokens = line.split(";", -1);
            for (int c = 0; c < tokens.length; c++) {
                String token = tokens[c];
                if (token.isEmpty()) continue;

                Coordinate coord = new Coordinate(Coordinate.indexToColumn(c + 1), r + 1);
                Content content = parseToken(token);
                spreadsheet.setCellContent(coord, content);
            }
        }
        return spreadsheet;
    }

    private Content parseToken(String token) {
        if (token.startsWith("=")) {
            // S2V rule: convert ',' separating function args back into ';'
            return new FormulaContent(token.replace(',', ';'));
        }
        try {
            double num = Double.parseDouble(token);
            return new NumericalContent(num);
        } catch (NumberFormatException e) {
            return new TextContent(token);
        }
    }
}
