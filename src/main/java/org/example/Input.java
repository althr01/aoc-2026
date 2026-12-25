package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class Input {

    private Input() {}

    public static List<String> readLines(String path) {
        try (var stream = Input.class.getResourceAsStream(path)) {

            if (stream == null) {
                throw new IllegalArgumentException("File not found: " + path);
            }

            try (var reader = new BufferedReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8))) {

                return reader.lines().toList();
            }

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
