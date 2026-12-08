package nyc.survey;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import nyc.survey.model.Sighting;
import nyc.survey.parse.CsvParser;
import nyc.survey.report.SurverAggregator;
import nyc.survey.report.SummaryReport;

public class Main {
    public static void main(String[] args) throws IOException {
        String sightingsFileName = "sightings.csv";
        List<Sighting> sightings = CsvParser.parse(sightingsFileName);
        // System.out.println(sightings);

        Map<String, Integer> countBySpecies = SurverAggregator.countBySpecies(sightings);
        Map<String, Integer> countByBorough = SurverAggregator.countByBorough(sightings);
        // System.out.println(countBySpecies);
        // System.out.println(countByBorough
        String summaryReport = SummaryReport.render(sightings, 0);
        System.out.println(summaryReport);
    }
}