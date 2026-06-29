package compiler.generator;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class GeneratedFile {
    private final String relativePath;
    private final String content;

    public GeneratedFile(String relativePath, String content) {
        this.relativePath = relativePath;
        this.content = content;
    }

    public String getRelativePath() {
        return relativePath;
    }

    public String getContent() {
        return content;
    }

    public void writeTo(Path baseDirectory) throws IOException {
        Path outputPath = baseDirectory.resolve(relativePath);
        Path parent = outputPath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(outputPath, content, StandardCharsets.UTF_8);
    }
}
