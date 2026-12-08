package nyc.survey.parse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import nyc.survey.model.Sighting;

public class CsvParser {
    // reject row whose species that is blank after stripping
    // reject row whose lat or long wont parse as bigdecimal
    // collect rejected rows and return good and bad ones

    public static List<Sighting> parse(String fileName) throws IOException {
        List<String> lines = importCsv(fileName);
        return lines.stream().filter(line -> !line.isBlank()).skip(1).map(line -> toSighting(line)).toList();
    }

    public static List<String> importCsv(String fileName) throws IOException {
        try (InputStream in = CsvParser.class.getClassLoader().getResourceAsStream(fileName)) {
            if (in == null) {
                throw new IllegalStateException(fileName + " is not part of the classpath");
            }
            List<String> lines = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)).lines().toList();
            return lines;
        }
    }

    private static Sighting toSighting(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) {
            throw new IllegalArgumentException("Expected 5 fields, got " + parts.length + ": " + line);
        } else if (parts.length > 5) {
            // Would probably want a check for the right fields
            parts = Arrays.copyOf(parts, 5);
        }
        return new Sighting(parts[0].strip(), parts[1].strip(), new BigDecimal(parts[2].strip()),
                new BigDecimal(parts[3].strip()), Integer.parseInt(parts[4].strip()));
    }
}
