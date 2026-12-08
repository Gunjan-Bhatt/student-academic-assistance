# Student Academic Assistance System (Android)

A Java-based Android starter application for academic resource management with separate Student and Teacher roles. The resume describes Android Studio, Java, authentication, and a MySQL backend.

## Current starter features
- Main screen with Student and Teacher role entry points.
- Android Gradle project structure.
- Starter MySQL schema for users and academic resources.
- Architecture notes for connecting the app to a secure backend.

## Technology
Java, Android Studio, Android XML/SDK, MySQL.

## Open and run
1. Open this repository in Android Studio.
2. Install the Android SDK required by the Gradle configuration.
3. Allow Gradle sync to complete.
4. Run the app on an emulator or Android device.

## Database
The starter schema is in `database/schema.sql`. It defines users with Student/Teacher roles and academic resources.

## Important scope and security note
This is a starter scaffold, not a reconstruction of an unavailable original app. Full login screens, password verification, teacher resource CRUD, student resource views, and a backend API still need to be implemented and tested. The Android app should communicate with a secured HTTPS backend; do not embed MySQL credentials in the mobile app. Store password hashes, not plaintext passwords.

## License
MIT
