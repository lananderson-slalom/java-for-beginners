package nyc.survey;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

import nyc.survey.model.ParseResult;
import nyc.survey.parse.SightingsCsvParser;
import nyc.survey.service.SurveyAggregatorService;
import nyc.survey.view.ConsoleSummaryView;

public class Main {
    public static void main(String[] args) throws IOException {
        ParseResult sightings = SightingsCsvParser.parse();
        System.out.println(sightings);
        System.out.println(Arrays.toString(sightings.goodSightings()));
        System.out.println(Arrays.toString(sightings.badSightings()));

        // ! These still need to be worked on
        Map<String, Integer> countBySpecies = SurveyAggregatorService.countBySpecies(sightings);
        Map<String, Integer> countByBorough = SurveyAggregatorService.countByBorough(sightings);
        System.out.println(countBySpecies);
        System.out.println(countByBorough);
        String summaryReport = ConsoleSummaryView.render(sightings, 0);
        System.out.println(summaryReport);
    }
}