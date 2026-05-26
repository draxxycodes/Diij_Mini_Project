Priyabrata_Dash - Mini Project
=================================

Package: pkg2341004173 (adjusted from requested numeric package name)
Project name: Priyabrata_Dash

Package: 2341004173 (note: numeric package names are invalid in Java; the sources use `pkg2341004173`)

Overview
--------
This is a compact, runnable Java console application demonstrating an end-to-end JDBC
Library Loan Management System using Apache Derby (embedded).

Structure
---------
- src/pkg2341004173/ConnectionManager.java
- src/pkg2341004173/SchemaInitializer.java
- src/pkg2341004173/BusinessLogic.java
- src/pkg2341004173/PerformanceEvaluator.java
- src/pkg2341004173/MainApp.java

Build & Run
-----------
Ensure Derby jars are on your classpath. If Derby is installed and added to PATH, you
can compile and run with (from this folder):

```bash
javac -d out -sourcepath src src/pkg2341004173/*.java
 Java package identifiers cannot start with a digit; the code therefore uses
 `pkg2341004173` to reflect the requested numeric id while staying Java-valid.
 The embedded database `PriyabrataDB` is created in the working directory. The CLI
 offers options to initialize schema, register members, add books, process loans,
 and run basic performance evaluations. The performance runner writes `perf_report.csv`.

Run script
----------
I included `run.sh` which compiles sources into `out/` and runs `pkg2341004173.MainApp`.
If you have Derby's `derby.jar` path, set the `DERBY_JAR` environment variable before running.

Example:

```bash
export DERBY_JAR=/path/to/derby/lib/derby.jar
./run.sh
```
Notes
-----
- The requested numeric package name `2341004173` is invalid in Java. I used
  `pkg2341004173` instead to keep the project unique and valid.
- The embedded database `PriyabrataDB` is created in the working directory. The CLI
  offers options to initialize schema, register members, add books, process loans,
  and run basic performance evaluations. The performance runner writes `perf_report.csv`.
