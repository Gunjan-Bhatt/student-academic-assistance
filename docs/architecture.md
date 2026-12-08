# Architecture Notes

## Suggested request flow
Android application → HTTPS backend API → MySQL database.

The Android client should not contain database credentials or connect directly to a publicly exposed MySQL server. The backend should authenticate users, enforce Student/Teacher authorization, validate requests, and access the database.

## Roles
- Student: view academic resources.
- Teacher: create and manage academic resources.

## Current repository scope
This repository contains a starter Android activity and a sample relational schema. The complete original application's screens, backend API, and production authentication were not provided, so those parts must be adapted and completed against the real project requirements.

## Security checklist
- Store salted password hashes, never plaintext passwords.
- Keep secrets in server-side environment variables.
- Use HTTPS.
- Check role permissions on the backend for every protected action.
