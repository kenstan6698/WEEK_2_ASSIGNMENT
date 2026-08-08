# Week 2 Assignment

This repository contains the Java solutions for the Week 2 programming assignment.

## Contents

- `QUESTION1`: Checks whether a PIN has exactly four characters.
- `QUESTION2`: Reverses every word in an input sentence.
- `QUESTION3`: Parses and validates a three-field inventory record.
- `QUESTION4`: Normalizes and validates a 13-character publisher code.
- `QUESTION5`: Counts non-stop words in feedback and prints frequencies.

## Requirements

- Java Development Kit (JDK) 16 or newer. Question 5 uses `Stream.toList()`.

## Running a question

Open a PowerShell or terminal window in the selected question directory, then compile and run `Main.java`:

```text
javac Main.java
java Main
```

Question 2 expects a sentence from standard input. Question 3 expects a comma-separated inventory record, for example:

```text
Laptop,SKU-100,25
```

Question 1, Question 4, and Question 5 use the sample data defined in their `main` methods.

Generated `.class` files are ignored by Git.