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

Match-Pattern-Detective uses a menu-driven interface that allows users to record matches, retrieve previous records, and analyze their performance.

The application follows this process:

1. **User Input:** The user selects an operation from the main menu.
2. **Match and Rally Recording:** The user enters match details and records individual rally information.
3. **Data Storage:** MatchFileManager manages saving and retrieving match information from the CSV file.
4. **Statistical Analysis:** PerformanceAnalyzer calculates match and rally statistics, including wins, losses, percentages, and unforced errors.
5. **Pattern Analysis:** PatternAnalyzer examines lost rallies by shot type and court area to identify potential weaknesses.
6. **Performance Reporting:** PerformanceReport organizes the results into a combined performance summary.

The application provides the following main menu options:

1. Record a New Match
2. View Match History
3. View Overall Statistics
4. Analyze Performance Patterns
5. Generate Performance Report
6. Exit

## 7. System Architecture

![System Architecture](docs/Architecture%20Diagram%20-%20Evana%20Gada.png)
