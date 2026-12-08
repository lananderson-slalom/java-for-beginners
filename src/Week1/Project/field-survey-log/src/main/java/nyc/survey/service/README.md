# service

This package contains application rules and calculations. Services work with model data and produce results for a controller or view, without handling input/output formatting or knowing how source files are stored.

For example, `SurveyReportService` could calculate a survey summary from a list of sightings.

## Existing project files and functions

- `report/SurverAggregator.java` should be transferred here and renamed to correct the `Surver` typo.
- `countBySpecies()` totals recorded counts per species.
- `countByBorough()` totals recorded counts per borough.
- The grouping, distinct-species calculations, and coordinate-average calculation (the `average()` helper) currently inside `report/SummaryReport.render()` belong in a service if the view is to focus only on display.

This README is a folder guide only; no Java files have been moved.
