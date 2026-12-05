package nyc.survey.report;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import nyc.survey.model.Sighting;

public class SurverAggregator {
    // deduplicate
    public static Map<String, Integer> countBySpecies(List<Sighting> sightings) {
        Map<String, Integer> count = sightings.stream().collect(Collectors.toMap(
                Sighting::species,
                Sighting::count,
                Integer::sum));
        return count;
    };

    public static Map<String, Integer> countByBorough(List<Sighting> sightings) {
        Map<String, Integer> count = sightings.stream().collect(Collectors.toMap(
                Sighting::borough,
                Sighting::count,
                Integer::sum));
        return count;
    };
}
