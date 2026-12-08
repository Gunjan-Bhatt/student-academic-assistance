# Student Academic Assistance System (Android)

An Android application concept for academic resource management with separate Student and Teacher roles, authentication, and a MySQL-backed data layer, matching the project description in the portfolio.

## Intended modules
- Authentication and role selection.
- Student-facing academic resource view.
- Teacher-facing resource management.
- Relational database schema for users and resources.

## Technology
Java, Android Studio, XML layouts, MySQL.

## Repository contents
- `app/`: Android application source.
- `database/schema.sql`: starter relational schema.
- `docs/`: architecture and setup notes.

## Important implementation note
This repository is a clean starter scaffold, not a copy of an unavailable original application. The database schema and screens must be adapted to the actual app requirements. Do not place database passwords or production credentials in source control. A mobile app should normally access MySQL through a secured backend API rather than connect directly to a database exposed on the internet.

## Build
Open the project in Android Studio and allow Gradle sync. Use a current Android SDK and JDK compatible with the Gradle Android plugin.

## License
MIT
