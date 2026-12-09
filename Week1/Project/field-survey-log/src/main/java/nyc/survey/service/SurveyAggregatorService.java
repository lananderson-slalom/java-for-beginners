package nyc.survey.service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import nyc.survey.model.ParseResult;
import nyc.survey.model.Sighting;

public class SurveyAggregatorService {
    // deduplicate
    public static Map<String, Integer> countBySpecies(ParseResult sightings) {
        Map<String, Integer> count = Arrays.stream(sightings.goodSightings()).collect(Collectors.toMap(
                Sighting::species,
                Sighting::count,
                Integer::sum));
        return count;
    };

    public static Map<String, Integer> countByBorough(ParseResult sightings) {
        Map<String, Integer> count = Arrays.stream(sightings.goodSightings()).collect(Collectors.toMap(
                Sighting::borough,
                Sighting::count,
                Integer::sum));
        return count;
    };
}
