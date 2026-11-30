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

- **Programming Language:** Java.
- **Libraries and Packages:** Java standard libraries, including java.util, java.io, and java.time, where used.
- **Data Storage:** CSV file storage, with match records saved in data/matches.csv.
- **External Data Sources:** None. Match and rally information is entered manually.
- **Development Environment:** IntelliJ IDEA and Java Development Kit.
- **Version Control:** Git and GitHub.

The application uses locally stored data and Java's standard libraries. No external APIs or third-party libraries are required.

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
