# Match-Pattern-Detective

## 1. Project Overview

Match-Pattern-Detective is a Java-based squash performance analysis tool designed to help players identify recurring mistakes, weaknesses, and performance patterns across multiple matches. The program records match statistics and rally outcomes, analyzes the collected data, and highlights areas where players consistently struggle.

## 2. Problem Statement

In squash, players often struggle to identify recurring patterns in their match performance like repeatedly losing rallies after certain shots, making unforced errors in specific areas of the court or being vulnerable to particular opponent strategies. These weaknesses can be difficult to recognize through memory alone, especially across multiple matches. I want to develop a tool that allows players to record and analyze their match statistics to make more informed decisions about what to improve in future training sessions and matches.

## 3. Project Goal

The goal of Match-Pattern-Detective is to develop a Java-based application that allows squash players to record match information, analyze rally outcomes, and identify recurring weaknesses across multiple matches. By organizing performance data and generating meaningful statistical summaries, the program aims to help players make more informed decisions about their training and improve their overall performance.

## 4. Minimum Viable Product (MVP) Scope

The completed MVP includes the following features:

- **Match Recording:** Enter match information, including the opponent, date, and match result.
- **Rally Recording:** Record individual rally outcomes, including shot types, court areas, and unforced errors.
- **Data Storage:** Save match and rally information in a CSV file.
- **Data Retrieval:** Access previously recorded matches and view their details.
- **Statistical Analysis:** Calculate match results, rally win percentages, and unforced error statistics.
- **Pattern Identification:** Analyze lost rallies by shot type and court area to identify potential weaknesses.
- **Performance Reports:** Generate combined summaries of match statistics and performance patterns.

## 5. Technology Stack

The project was developed using the following technologies and tools:

- **Programming Language:** Java, using object-oriented programming to organize the application's functionality into separate classes.
- **Java Libraries:** Standard Java libraries, including `java.util`, `java.io`, and `java.time`, for data structures, file handling, and date-related operations.
- **Data Storage:** CSV file storage. Match and rally information is stored locally in `data/matches.csv`, allowing records to be retrieved across application sessions.
- **Development Environment:** IntelliJ IDEA, used for writing, compiling, debugging, and testing the application.
- **Java Development Kit:** JDK 27, used during development.
- **Version Control:** Git, used to track changes throughout development, and GitHub, used to host the project repository.
- **External Tools:** No external APIs or third-party data sources are used. Match and rally information is entered manually by the user.

The application relies on Java's built-in functionality and locally stored CSV data, so no external database or API connection is required.

## 6. How It Works

Match-Pattern-Detective follows a menu-driven workflow that allows squash players to record match information, examine previous performances, and identify recurring weaknesses using their recorded match data.

The application is divided into different components that work together to manage match records, process rally information, calculate performance statistics, and generate performance reports.

### Application Workflow

**1. Recording Match Information**

When the application starts, the user is presented with a main menu containing six options. By selecting "Record a New Match", the user can enter the opponent's name, match date, and match result. The application then allows the user to record the individual rallies played during that match.

For each rally, the user records relevant information such as the shot type, court area, rally outcome, and whether an unforced error occurred. This creates a structured record of the player's performance throughout the match.

**2. Storing and Retrieving Match Data**

The recorded information is organized using the Match and Rally classes. MatchFileManager handles the storage and retrieval of this information through a CSV file.

When a match is recorded, its information and associated rally data are saved to the file. When the application is opened again, previously recorded matches can be loaded and accessed. This allows the user to maintain match records across multiple application sessions.

**3. Calculating Performance Statistics**

When the user selects "View Overall Statistics", PerformanceAnalyzer processes the recorded match data to calculate important performance measurements.

These include:
- Total matches played, won, and lost.
- Match win percentage.
- Total rallies won and lost.
- Rally win percentage.
- Total unforced errors.
- Average unforced errors per match.

These statistics provide an overview of the player's performance and help establish a numerical basis for evaluating match results.

**4. Identifying Performance Patterns**

The PatternAnalyzer class examines the recorded rally information to identify possible weaknesses in the player's performance.

It groups rally outcomes according to shot type and court area, then calculates the percentage of rallies lost within each category. It also examines where unforced errors occur.

For example, if a player repeatedly loses rallies after playing a particular shot, the analysis can highlight that shot as an area requiring further attention. Similarly, if a high proportion of lost rallies occur in a particular court area, this may indicate a weakness in that part of the court.

**5. Generating Performance Reports**

The PerformanceReport class brings the statistical results and pattern analysis together into a combined performance report.

This allows the user to examine overall match statistics alongside more specific findings about shot types, court areas, and unforced errors. The report helps translate individual match records into information that can guide future training and performance improvement.

### Main Menu Options

The application provides six main operations:

1. Record a New Match
2. View Match History
3. View Overall Statistics
4. Analyze Performance Patterns
5. Generate Performance Report
6. Exit

Each option provides access to a different part of the application's functionality, allowing users to record new information or examine previously stored performance data.

## 7. System Architecture

![System Architecture](docs/Architecture%20Diagram%20-%20Evana%20Gada.png)

## 8. Setup and Running Instructions

### Prerequisites

Before running the application, make sure the following are installed:

- **Java JDK:** JDK 27 or a compatible version required by the project.
- **Git:** Required to clone the project repository.
- **Terminal:** macOS Terminal, Windows Command Prompt, or another command-line interface.

### Step 1: Clone the Repository

Open a terminal and run:

    git clone https://github.com/evanagada/Match-Pattern-Detective.git

### Step 2: Navigate to the Project Directory

    cd Match-Pattern-Detective

### Step 3: Compile the Application

    mkdir -p out
    javac -d out src/*.java

### Step 4: Run the Application

    java -cp out Main

Once the application starts, the main menu will appear in the terminal. Enter the number corresponding to the operation you want to perform.

### Data Storage

The application stores recorded match information in `data/matches.csv`. This file allows previously recorded matches to be retrieved when the application is run again. New match records are saved locally as the user records additional matches.

## 9. Example Run

The following example demonstrates how Match-Pattern-Detective processes a recorded squash match and generates performance findings.

### Example Input

The user records a match against Alex with the following information:

| Attribute | Input |
|---|---|
| Opponent | Alex |
| Match Date | 29-11-2026 |
| Match Result | Won |

The user then records five rallies:

| Rally | Shot Type | Court Area | Outcome | Unforced Error |
|---|---|---|---|---|
| 1 | Drive | Back Left | Won | No |
| 2 | Drop | Front Right | Lost | Yes |
| 3 | Boast | Front Left | Won | No |
| 4 | Drive | Back Left | Lost | Yes |
| 5 | Volley | Back Right | Won | No |

### Example Output

After recording the match, the application calculates the following statistics:

| Statistic | Result |
|---|---:|
| Matches Played | 1 |
| Matches Won | 1 |
| Matches Lost | 0 |
| Match Win Percentage | 100% |
| Total Rallies | 5 |
| Rallies Won | 3 |
| Rallies Lost | 2 |
| Rally Win Percentage | 60% |
| Unforced Errors | 2 |
| Average Unforced Errors per Match | 2.00 |

### Performance Pattern Findings

The pattern analysis identifies the following results:

- **Drop Shots:** 1 rally recorded, with a 100% loss rate.
- **Front Right Court Area:** 1 rally recorded, with a 100% loss rate.
- **Unforced Errors:** 2 errors recorded, occurring during a Drop shot and a Drive.

These findings demonstrate how the application uses individual rally records to identify possible areas of weakness.

Since the example contains only five rallies from one match, the results should be treated as preliminary indicators. Additional match data would provide a more reliable basis for identifying recurring performance patterns.

## 10. Project Roadmap

The following tasks were completed during the development of the Match-Pattern-Detective MVP:

- [x] Establish the project concept and define the problem statement.
- [x] Create the initial project structure and GitHub repository.
- [x] Design and implement the Match class.
- [x] Design and implement the Rally class.
- [x] Develop the main menu and user navigation.
- [x] Implement match and rally recording.
- [x] Implement CSV-based data storage.
- [x] Implement match history and individual match retrieval.
- [x] Develop overall performance statistics.
- [x] Implement performance pattern analysis by shot type and court area.
- [x] Develop combined performance reports.
- [x] Implement input validation.
- [x] Test the application's main features and data persistence.
- [x] Complete the MVP and video walkthrough.

### Future Tasks

- [ ] Implement comparisons across multiple matches.
- [ ] Add graphical representations of performance trends.
- [ ] Develop personalized training recommendations.
- [ ] Introduce long-term performance tracking.

## 12. Eisenhower Matrix

![Eisenhower Matrix](<docs/Eisenhower Matrix - Evana Gada.png>)

## 13. Demo

The video walkthrough demonstrates the completed Match-Pattern-Detective application, including its main features, a live demonstration of the application, selected parts of the implementation, and potential future improvements.

**Video Walkthrough:** https://drive.google.com/file/d/14V6lfgaPwCu6wBkJbYb2KfI30D6sUV5X/view?usp=sharing

