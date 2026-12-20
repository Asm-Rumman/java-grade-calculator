# Java Grade Calculator

A console program that turns marks for several subjects into percentages, letter grades, grade points and an overall GPA on a 5.0 scale (Bangladesh-style).

## Features
- Enter marks obtained and full marks for any number of subjects
- Letter grade and grade point per subject (80+ is A+ / 5.0, 33-39 is D / 1.0, below 33 is F / 0.0)
- A failed subject makes the overall GPA 0.0
- Rejects invalid marks and asks again instead of crashing
- Built-in tests with --test

## How to run
Needs JDK 11 or newer.

~~~
javac GradeCalculator.java
java GradeCalculator
java GradeCalculator --test
~~~

## Notes
The grade boundaries in this project follow a common 5.0 scheme. Check your own institution's table before relying on the results, and change the letter and gradePoint methods if it differs.
