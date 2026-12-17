# GPA Calculator

A Java console application that calculates semester GPA and cumulative
CGPA for university students, by Ahmed Chandio, CS (AI) student at
IBA Sukkur.

## Features
- Semester GPA from course credit hours and grade points (4.0 scale)
- CGPA combining previous semesters with the current semester
- Simple console input, no external libraries

## Formula
Semester GPA = sum(creditHours x gradePoints) / sum(creditHours)

CGPA = (previousCGPA x previousCredits + semesterGPA x semesterCredits)
       / (previousCredits + semesterCredits)

## Run
```bash
javac GPACalculator.java
java GPACalculator
```

## Example
3 courses: (3 credits, 4.0), (3 credits, 3.7), (2 credits, 3.3)
Semester GPA = (12 + 11.1 + 6.6) / 8 = 3.71
