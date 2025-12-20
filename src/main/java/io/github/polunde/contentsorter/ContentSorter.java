package io.github.polunde.contentsorter;

import java.nio.file.*;
import java.util.*;

import io.github.polunde.contentsorter.model.DataType;
import io.github.polunde.contentsorter.util.TypeDetector;

public class ContentSorter
{
    private final SorterConfig config;
    private final TypeDetector typeDetector;

    private int totalFilesProcessed = 0;
    private int totalLinesProcessed = 0;
    private final Map<DataType, Integer> typeStatistics = new EnumMap<>(DataType.class);

}
