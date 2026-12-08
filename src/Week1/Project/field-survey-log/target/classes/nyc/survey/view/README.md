# view

This package contains the presentation layer: classes that format and display information to a user. A view can be a console report, a web page, or a graphical screen. It should present prepared data rather than load CSV files or perform business calculations.

For example, `ConsoleSummaryView` could take a prepared survey summary and print it in a readable layout.

## Existing project files and functions

- `report/SummaryReport.java` should be transferred here, potentially renamed `ConsoleSummaryView.java`.
- `render()` currently builds the report text. Its header, labels, and line formatting belong in the view.
- The grouping and average-coordinate calculations currently in `render()` should be moved to a service; the view can then format the service's result.

This README is a folder guide only; no Java files have been moved.
