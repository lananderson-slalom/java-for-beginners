package nyc.survey.parse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import nyc.survey.model.ParseResult;
import nyc.survey.model.Sighting;
import nyc.survey.repository.CsvSightingRepository;

public class SightingsCsvParser {

    public static ParseResult parse() throws IOException {
        List<String> sightingsList = CsvSightingRepository.importSightingCSV();
        List<Sighting> goodSightings = new ArrayList<>();
        List<String> badSightings = new ArrayList<>();

        for (String sightingItem : sightingsList.stream().filter(line -> !line.isBlank()).skip(1).toList()) {
            try {
                goodSightings.add(csvItemToSighting(sightingItem));
            } catch (IllegalArgumentException e) {
                badSightings.add(sightingItem);
            }
        }

        return new ParseResult(goodSightings.toArray(Sighting[]::new),
                badSightings.toArray(String[]::new));
    }

    private static Sighting csvItemToSighting(String csvItem) {
        String[] csvParts = csvItem.split(",");
        if (csvParts.length < 5) {
            throw new IllegalArgumentException("Expected 5 fields, got " + csvParts.length + ": " + csvItem);
        } else if (csvParts.length > 5) {
            csvParts = Arrays.copyOf(csvParts, 5);
        }
        return new Sighting(csvParts[0].strip(), csvParts[1].strip(), new BigDecimal(csvParts[2].strip()),
                new BigDecimal(csvParts[3].strip()), Integer.parseInt(csvParts[4].strip()));
    }
}
