package com.github.stevecalder.adventofcode2026;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.github.stevecalder.adventofcode2026.util.Config;
import com.github.stevecalder.adventofcode2026.util.InputUtil;
import com.google.inject.AbstractModule;

public class AdventOfCodeModule extends AbstractModule {
    @Override
    protected void configure() {
        try {
            Config config = this.initConfig();

            bind(Config.class).toInstance(config);
            bind(InputUtil.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Config initConfig() throws Exception {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

        Path workingDirectory = Path.of("").toAbsolutePath().normalize();
        for (Path directory = workingDirectory; directory != null; directory = directory.getParent()) {
            Path configPath = directory.resolve("config.yaml");
            if (Files.isRegularFile(configPath)) {
                return mapper.readValue(configPath.toFile(), Config.class);
            }
        }

        throw new FileNotFoundException("Could not find config.yaml in " + workingDirectory
                + " or any parent directory");
    }

}
