# Loan Calculator Android Application

A native Android application built in Java that demonstrates SQLite database integration with multiple activities and efficient data display using a RecyclerView.

## Features
* **Multi-Activity Flow:** Three distinct screens for user registration, loan calculation, and data summary.
* **SQLite Integration:** Uses two relational tables (`users` and `loans`) to store data persistently.
* **Automated Calculation:** Processes loan interest based on Principal, Rate, and Duration retrieved from the database.
* **RecyclerView Implementation:** Replaces standard String Buffers with an optimized, scrollable list to display summary records.

## Project Structure
* **MainActivity:** Captures the applicant's name and initializes the database record.
* **LoanActivity:** Accepts financial inputs, calculates interest, and updates the database.
* **SummaryActivity:** Displays a joined view of user and loan data using a RecyclerView.
* **DatabaseHelper:** Manages SQL queries, table creation, and data insertion/retrieval.

## Database Schema
The app utilizes two tables linked via a Foreign Key:
1. **users**: Contains `id` (PK) and `name`.
2. **loans**: Contains `loan_id` (PK), `user_id` (FK), `principal`, `duration`, `rate`, and `interest`.

## How to Use
1. Clone the repository.
2. Open the project in Android Studio.
3. Build and run the app on an emulator or physical device.
4. Enter a name, then input loan parameters to see the calculated interest and final summary.

## Tech Stack
* Language: Java
* Database: SQLite
* UI: XML (View System)
* List Component: RecyclerView
