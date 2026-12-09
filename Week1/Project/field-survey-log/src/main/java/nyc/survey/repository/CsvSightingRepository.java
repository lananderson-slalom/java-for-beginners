package nyc.survey.repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CsvSightingRepository {

    // Import CSV
    // Remove header and Blanks

    public static List<String> importSightingCSV() throws IOException {
        // Returning the call directly is clear and avoids an unnecessary temporary
        // variable when the method just delegates
        // A local variable makes sense if you’ll transform, validate, or log the result
        // before returning it.
        return importCSV("sightings.csv");
    }

    private static List<String> importCSV(String fileName) throws IOException {
        try (InputStream csvInputStream = CsvSightingRepository.class.getResourceAsStream("/" + fileName)) {
            if (csvInputStream == null) {
                throw new IllegalStateException(fileName + " is not part of the classpath");
            }
            List<String> csvList = new BufferedReader(new InputStreamReader(csvInputStream, StandardCharsets.UTF_8))
                    .lines().toList();
            return csvList;
        }
    }
}
