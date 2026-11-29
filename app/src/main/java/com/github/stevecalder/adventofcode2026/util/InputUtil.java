package com.github.stevecalder.adventofcode2026.util;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import com.google.inject.Inject;

public class InputUtil {

    private Config config;

    @Inject
    public InputUtil(Config config) {
        this.config = config;
    }

    public String getInputPath(String day) throws IOException, InterruptedException {
        Path path = Paths.get(this.config.directory());

        if (!Files.isDirectory(path)) {
            Files.createDirectories(path);
        }

        String inputPath = this.config.directory() + "/day" + day + ".txt";

        if (!Files.isRegularFile(Paths.get(inputPath))) {
            downloadInputFile(day, inputPath);
        }

        return inputPath;
    }

    public void downloadInputFile(String day, String path) throws IOException, InterruptedException {
        String url = String.format(this.config.urlTemplate(), day);

        URI uri = URI.create(url);
        Path destPath = Paths.get(path);

        HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();

        HttpRequest request = HttpRequest.newBuilder(uri)
                .header("Cookie", "session=" + this.config.session())
                .GET().build();

        HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(destPath));

        if (response.statusCode() != 200) {
            throw new IOException("Download for input file failed with HTTP status: " + response.statusCode());
        }
    }

    public List<String> getInput(String day) throws IOException, InterruptedException {
        Path path = Paths.get(getInputPath(day));

        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        return lines;
    }

}
