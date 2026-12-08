# repository

This package contains classes that load and save application data. A repository hides the details of where data comes from, such as a classpath resource or a database, and provides usable model objects to the rest of the application.

For example, `CsvSightingRepository` could load the sightings CSV and return parsed `Sighting` records.

## Existing project files and functions

- `parse/CsvParser.java` should be transferred here, potentially renamed `CsvSightingRepository.java`.
- `parse()` loads CSV lines and creates the list of sightings.
- `importCsv()` locates and reads the classpath resource.
- `toSighting()` converts one CSV row into a `Sighting`.

This README is a folder guide only; no Java files have been moved.
