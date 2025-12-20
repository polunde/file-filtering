package io.github.polunde.contentsorter.util;

import io.github.polunde.contentsorter.model.DataType;

public class TypeDetector {
    public DataType detectType(String line) {
        if (line == null || line.isEmpty()) { return DataType.STRING; }
        if (isInteger(line)) { return DataType.INTEGER; }
        if (isFloat(line)) { return DataType.FLOAT; }
        return DataType.STRING;
    }

    private boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isFloat(String str) {
        try {
            Double.parseDouble(str);
            return str.contains(".") || str.toLowerCase().contains("e");
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
