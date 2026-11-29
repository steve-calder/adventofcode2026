package com.github.stevecalder.adventofcode2026;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.github.stevecalder.adventofcode2026.util.Config;

public final class ConfigLoader {
    private ConfigLoader() {
    }

    public static Config load() throws java.io.IOException {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        return mapper.readValue(findFile("config.yaml").toFile(), Config.class);
    }

    public static Path findFile(String filename) throws FileNotFoundException {
        Path workingDirectory = Path.of("").toAbsolutePath().normalize();
        for (Path directory = workingDirectory; directory != null; directory = directory.getParent()) {
            Path configPath = directory.resolve(filename);
            if (Files.isRegularFile(configPath)) {
                return configPath;
            }
        }

        throw new FileNotFoundException("Could not find " + filename + " in " + workingDirectory
                + " or any parent directory");
    }

}
