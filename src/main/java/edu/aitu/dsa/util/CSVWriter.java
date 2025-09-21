package edu.aitu.dsa.util;

import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CSVWriter implements AutoCloseable {
    private final PrintWriter out;

    public CSVWriter(Path path, List<String> header) {
        try {
            out = new PrintWriter(Files.newBufferedWriter(path));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        writeRow(header);
    }

    public void writeRow(List<?> row) {
        boolean first = true;
        StringBuilder sb = new StringBuilder();
        for (Object c : row) {
            if (!first) sb.append(',');
            first = false;
            String s = String.valueOf(c);
            if (s.contains(",") || s.contains("\"")) {
                s = s.replace("\"", "\"\"");
                s = "\"" + s + "\"";
            }
            sb.append(s);
        }
        out.println(sb.toString());
        out.flush();
    }

    @Override public void close() {
        out.flush();
        out.close();
    }
}
