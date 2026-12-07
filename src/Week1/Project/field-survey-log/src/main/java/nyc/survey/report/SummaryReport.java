package nyc.survey.report;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import nyc.survey.model.Sighting;

public class SummaryReport {

    public static String render(List<Sighting> sightings, int rejectedRows) {

        // 1. Header block — StringBuilder
        StringBuilder header = new StringBuilder();
        header.append("NYC Ecology Field-Survey Log\n");
        header.append("Total Sightings: ").append(sightings.size()).append("\n");
        header.append("Distinct Species: ")
                .append(sightings.stream().map(Sighting::species).collect(Collectors.toSet()).size()).append("\n");

        // 2. Group by borough, sorted so output is stable across runs
        Map<String, List<Sighting>> byBorough = sightings.stream()
                .collect(Collectors.groupingBy(Sighting::borough, TreeMap::new, Collectors.toList()));

        // 3. One StringJoiner per borough line
        StringBuilder body = new StringBuilder();
        for (Map.Entry<String, List<Sighting>> entry : byBorough.entrySet()) {
            String borough = entry.getKey();
            List<Sighting> group = entry.getValue();

            String speciesList = group.stream().map(Sighting::species).distinct().sorted()
                    .collect(Collectors.joining(", "));

            // Average coordinates, formatted to 4dp
            BigDecimal lat = average(group, Sighting::latitude);
            BigDecimal lon = average(group, Sighting::longitude);

            StringJoiner line = new StringJoiner(" | ");
            line.add(borough);
            line.add("count=" + group.size());
            line.add("lat=" + lat);
            line.add("lon=" + lon);
            line.add("species=[" + speciesList + "]");

            body.append(line).append('\n');
        }
        return header.append('\n').append(body).toString();
    }

    private static BigDecimal average(List<Sighting> group,
            Function<Sighting, BigDecimal> field) {
        BigDecimal sum = group.stream()
                .map(field)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(group.size()), 10, RoundingMode.HALF_UP)
                .setScale(4, RoundingMode.HALF_UP);
    }
}
