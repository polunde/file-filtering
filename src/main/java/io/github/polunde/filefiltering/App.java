package io.github.polunde.filefiltering;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Callable;

import picocli.CommandLine;
import picocli.CommandLine.ArgGroup;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;
import picocli.CommandLine.Model.CommandSpec;

@Command(
    name = "ffiltering",
    version = "File Filtering 1.0.0",
    mixinStandardHelpOptions = true,
    description = "Утилита для фильтрации содержимого файлов"
)

public class App implements Callable<Integer>
{

    @Spec
    private CommandSpec spec;

    @Option(names = "-o",
        defaultValue = ".",
        description = "Директория для сохранения результатов"
    )
    private Path outputFiles;

    @Option(names = "-p",
        defaultValue = "",
        description = "Префикс"
    )
    private String prefix;

    @Option(names = "-a",
        description = "Режим добавления в существующий файл"
    )
    private boolean addition;

    @ArgGroup(exclusive = true, multiplicity = "0..1")
    private StatsGroup stats;

    static class StatsGroup{
        @Option(names = "-s",
            description = "Краткая статистика"
        )
        boolean shortStats;

        @Option(names = "-f",
            description = "Полная статистика"
        )
        boolean fullStats;
    }

    @Parameters(
        index = "0..*",
        description = "Файлы для обработки",
        paramLabel = "FILES"
    )
    private List<Path> inputPaths;

    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }
}
