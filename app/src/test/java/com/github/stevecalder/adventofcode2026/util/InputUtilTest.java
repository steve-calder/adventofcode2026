package com.github.stevecalder.adventofcode2026.util;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class InputUtilTest {
    @TempDir
    Path directory;

    @Test
    void sampleOverridesAllDaysWithoutDownloading() throws Exception {
        Path sample = directory.resolve("sample.txt");
        Files.writeString(sample, "example\ninput\n");
        Path cache = directory.resolve("cache");
        InputUtil input = new InputUtil(new Config("", cache.toString(), "invalid-url"), sample);

        assertEquals(java.util.List.of("example", "input"), input.getInput("1"));
        assertEquals(java.util.List.of("example", "input"), input.getInput("12"));
        assertFalse(Files.exists(cache));
    }

    @Test
    void emptySampleIsValidAndMissingSampleDoesNotDownload() throws Exception {
        Path sample = directory.resolve("sample.txt");
        Files.createFile(sample);
        InputUtil input = new InputUtil(new Config("", directory.toString(), "invalid-url"), sample);

        assertTrue(input.getInput("1").isEmpty());
        Files.delete(sample);
        assertThrows(IOException.class, () -> input.getInput("1"));
        assertFalse(Files.exists(directory.resolve("day1.txt")));
    }

    @Test
    void savesSuccessfulResponse() throws Exception {
        withResponse(200, "123\n456\n", input -> {
            Path destination = Path.of(input.getInputPath("1"));
            assertEquals("123\n456\n", Files.readString(destination));
        });
    }

    @Test
    void failedResponseDoesNotCreateCachedFile() throws Exception {
        withResponse(404, "Input is not available yet", input -> {
            IOException error = assertThrows(IOException.class, () -> input.getInputPath("1"));
            assertTrue(error.getMessage().contains("404"));
            assertFalse(Files.exists(directory.resolve("day1.txt")));
        });
    }

    @Test
    void failedResponseDoesNotOverwriteExistingFile() throws Exception {
        Path destination = directory.resolve("day1.txt");
        Files.writeString(destination, "existing input\n");
        withResponse(500, "Server error", input -> {
            assertThrows(IOException.class, () -> input.downloadInputFile("1", destination.toString()));
            assertEquals("existing input\n", Files.readString(destination));
        });
    }

    private void withResponse(int status, String body, InputCheck check) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, bytes.length);
            try (var output = exchange.getResponseBody()) {
                output.write(bytes);
            }
        });
        server.start();
        try {
            String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/day%s/input";
            check.run(new InputUtil(new Config("test-session", directory.toString(), url)));
        } finally {
            server.stop(0);
        }
    }

    private interface InputCheck {
        void run(InputUtil input) throws Exception;
    }
}
