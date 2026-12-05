package nyc.survey.model;

import java.math.BigDecimal;

public record Sighting(String species, String borough, BigDecimal latitude, BigDecimal longitude, int count) {}
