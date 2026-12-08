# controller

This package contains controllers that coordinate an application's workflow. A controller receives or initiates an action, asks repositories and services to do the work, then passes results to a view. It should not contain CSV parsing, report calculations, or presentation formatting itself.

For example, a `SurveyController` could load sightings through a repository, request a summary from a service, and ask a console view to display it.

## Existing project logic to transfer

- There is no controller class yet. The workflow currently in `Main.main()`—loading sightings, invoking aggregations, rendering the report, and printing it—should be coordinated by a new controller.

This README is a folder guide only; no Java files have been moved.
