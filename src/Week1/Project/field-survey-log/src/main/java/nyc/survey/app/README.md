# app

This package contains the application's entry point and startup wiring. It is the layer that starts the program and connects the controller with its repository, service, and view.

For example, `Main.java` can create the application components and call the controller to run the survey workflow.

## Existing project files

- `Main.java` currently lives in the parent `nyc.survey` package. Its `main()` method belongs here as the entry point. When the project is transferred to MVC, keep startup setup here and move workflow coordination into a controller.

This README is a folder guide only; no Java files have been moved.
