package io.github.polunde.contentsorter.model;

public enum DataType {
    STRING("Строки", "strings.txt"),
    INTEGER("Целые числа", "integers.txt"),
    FLOAT("Числа с плавающей точкой", "floats.txt");

    private final String displayName;
    private final String fileName;

    DataType(String displayName, String fileName) {
        this.displayName = displayName;
        this.fileName = fileName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getFileName() {
        return fileName;
    }
}
