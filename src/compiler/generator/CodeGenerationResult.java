package compiler.generator;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CodeGenerationResult {
    private final List<GeneratedFile> files;
    private final boolean success;
    private final String message;

    public CodeGenerationResult(boolean success, String message) {
        this.files = new ArrayList<>();
        this.success = success;
        this.message = message;
    }

    public void addFile(GeneratedFile file) {
        if (file != null) {
            files.add(file);
        }
    }

    public List<GeneratedFile> getFiles() {
        return Collections.unmodifiableList(files);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public void printSummary() {
        System.out.println(message);
        for (GeneratedFile file : files) {
            System.out.println("Generated: " + file.getRelativePath());
        }
    }

    public void writeAll(Path outputDirectory) throws IOException {
        for (GeneratedFile file : files) {
            file.writeTo(outputDirectory);
        }
    }
}
