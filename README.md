# Kata 2 — Input, Output, and Data Loading (`InputStream` / `OutputStream`)

## Objective

This kata practices decoupled input and output design in Java using `InputStream` and `OutputStream`. The program reads a tabular CSV dataset about video games, validates and transforms each row into a domain object, computes an aggregated summary by platform, and writes the result to different destinations without coupling business logic to any specific data source or target.

## Requirements and Dependencies

* **JDK:** OpenJDK 24 (`24.0.2`)
* **Build tool:** Apache Maven
* **External dependencies:** None (Java standard library only)

## Project Structure

```text
kata2/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── software/ulpgc/kata2/
        │       ├── Game.java
        │       ├── GameLoader.java
        │       ├── CsvGameLoader.java
        │       ├── GameStatistics.java
        │       ├── SummaryWriter.java
        │       └── Main.java
        └── resources/
            └── games.csv
```

### Main Classes

| Component | Type | Responsibility |
| :--- | :--- | :--- |
| `Game` | `record` | Immutable domain entity representing a single dataset row (`title`, `platform`, `genre`, `year`, `salesMillions`). |
| `GameLoader` | `interface` | Defines the input boundary by accepting only an `InputStream` and returning a `List<Game>`. |
| `CsvGameLoader` | `class` | CSV adapter that reads the stream in `UTF-8`, skips the header, validates each row's format, and throws `IllegalArgumentException` with descriptive messages on error (never returns `null`). |
| `GameStatistics` | `class` | I/O-independent transformation logic: groups and counts games by platform using a `TreeMap` to guarantee a reproducible, alphabetically sorted output. |
| `SummaryWriter` | `class` | Writes the summary to any `OutputStream` using `UTF-8` and `flush()` without closing the provided stream (avoiding closing `System.out`). |
| `Main` | `class` | Orchestrates the pipeline by connecting different `InputStream` and `OutputStream` instances to the same loading, transformation, and writing logic, catching and reporting errors cleanly. |

### Sample Output

```text
Run 1: FileInputStream - System.out
Games by platform:
PC: 4
PS4: 2
Switch: 4

Run 2: Resource InputStream - ByteArrayOutputStream
Games by platform:
PC: 4
PS4: 2
Switch: 4
```

## Explanatory Video

* **Video link (maximum length 7 minutes):** [Watch explanatory video](https://drive.google.com/file/d/1Yr15S4BS-4ZDTnDLr9tzSj5SElVtxTMO/view?usp=sharing)

## Deliberate Repetition

The kata was repeated multiple times while keeping the same core architecture (`Game`, `GameLoader`, `CsvGameLoader`, `GameStatistics`, `SummaryWriter`, and `Main`) to build fluency with stream handling and separation of concerns, introducing only small variations:

1. **Repetition 1:** Reading from a local file (`FileInputStream`) and writing to standard console output (`System.out`).
2. **Repetition 2:** Adding a second input source via classpath resource (`getResourceAsStream("/games.csv")`) and writing to memory (`ByteArrayOutputStream`) while reusing the exact same transformation logic.
3. **Repetition 3:** Refining error handling in `CsvGameLoader` (column count validation, numeric parsing, and empty file handling) and centralizing the pipeline in `Main.run(...)`.

## Verification Evidence

All required normal and edge cases were manually verified:

| Test Case | Input / Scenario | Verified Result |
| :--- | :--- | :--- |
| **Valid file** | `FileInputStream("src/main/resources/games.csv")` to `System.out` | Outputs `PC: 4`, `PS4: 2`, `Switch: 4` with exit code `0`. |
| **Second input source** | Classpath resource `Main.class.getResourceAsStream("/games.csv")` | Produces the exact same summary without modifying `CsvGameLoader` or `GameStatistics`. |
| **Two output targets** | `System.out` and `ByteArrayOutputStream` | The output captured in memory matches the console output character for character. |
| **Non-existent path** | Temporarily changing `CSV_PATH` to `"missing.csv"` | Prints `Error: CSV file not found at 'missing.csv'.` to `System.err` without stopping the second run. |
| **Empty file** | Empty `ByteArrayInputStream` | `CsvGameLoader` returns an empty list (never `null`) and `SummaryWriter` outputs `No games found to summarize.`. |
| **Malformed row** | Row with the wrong number of columns or non-numeric year/sales | `CsvGameLoader` throws `IllegalArgumentException` specifying the line number and error reason. |
| **Order and source independence** | Reordering rows in `games.csv` and comparing across sources | Using `TreeMap` in `GameStatistics` consistently keeps the same alphabetically sorted output. |
