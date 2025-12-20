package io.github.polunde.contentsorter;

import java.nio.file.Path;
import java.nio.file.Paths;

public class SorterConfig {
    private final Path outputDir;
    private final String prefix;
    private final boolean appendMode;
    private final App.StatsMode statsMode;

    private SorterConfig(Builder builder) {
        this.outputDir = builder.outputDir;
        this.prefix = builder.prefix;
        this.appendMode = builder.appendMode;
        this.statsMode = builder.statsMode;
    }

    public Path getOutputDir(){ return outputDir; }
    public String getPrefix(){ return prefix; }
    public boolean isAppendMode() { return appendMode; }
    public App.StatsMode getStatsMode() { return statsMode; }

    public static class Builder
     {
        private Path outputDir = Paths.get(".");
        private String prefix = "";
        private boolean appendMode = false;
        private App.StatsMode statsMode = App.StatsMode.NONE;

        public Builder outputDir(Path outputDir){
            this.outputDir = outputDir;
            return this;
        }

        public Builder prefix(String prefix){
            this.prefix = prefix;
            return this;
        }

        public Builder appendMode(boolean appendMode){
            this.appendMode = appendMode;
            return this;
        }

        public Builder statsMode(App.StatsMode statsMode){
            this.statsMode = statsMode;
            return this;
        }

        public SorterConfig build(){
            return new SorterConfig(this);
        }

    } 

    
}
