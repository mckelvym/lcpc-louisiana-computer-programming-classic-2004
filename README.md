# LCPC: Louisiana Computer Programming Classic 2004

## About

A few sample solutions during the UL Lafayette "Louisiana Computer Programming Classic" (LCPC) held spring 2004.

## Context

I wrote these solutions with my teammates on Team 13. The problem statements are not in this repository. Each Java solution is a small Swing window with input fields and a Calculate button. Problem 5 also has a console version in C++.

| Problem | File | Task |
|---|---|---|
| [5](#problem-5-growth) | [Growth.java](Growth.java), [problem5.cpp](problem5.cpp) | Logistic growth |
| [6](#problem-6-ad-luna-ad-astra) | [AdLuna.java](AdLuna.java) | Travel time from acceleration and distance |
| [8](#problem-8-hamming) | [Hamming.java](Hamming.java) | Hamming code check and correction |
| [9](#problem-9-circumference) | [Circumference.java](Circumference.java) | Circumference from two points |
| [10](#problem-10-rover) | [Rover.java](Rover.java) | A rover on a grid with obstacles |

## Compile and run

Java solutions:

1. Compile all solutions with `javac *.java`.
2. Run one solution with `java` and the class name, for example `java Growth`.

C++ version of problem 5:

1. Compile it with `g++ -o problem5 problem5.cpp`.
2. Run it with `./problem5`.

## Problem 5: Growth

- **Input:** an initial value and a rate.
- **Output:** each value of `usage = rate * usage * (1 - usage)`, for a maximum of 100 steps. The calculation stops when the value is 1 or more.
- **Example:** in a test run, the C++ version used an initial value of 0.5 and a rate of 3.2. The values went into a cycle between 0.513 and 0.799.
- **Known limitation:** the Java version starts from a random value. It does not use the initial value. The C++ version uses the initial value.

## Problem 6: Ad Luna, Ad Astra

- **Input:** the acceleration and the distance in kilometers.
- **Output:** the time in days.
- **Calculation:** the solution divides the acceleration by 2 and changes the distance to meters. Then it calculates `t = sqrt(2 * distance / acceleration)` in seconds and changes `t` to days.
- **Known limitation:** the solution shows only the first five characters of the result. A result with fewer than five characters, for example `1.0`, causes an exception.

## Problem 8: Hamming

- **Input:** a 7-bit string with parity bits at positions 1, 2, and 4.
- **Output:** "Correct" or "Incorrect", and the corrected string.
- **Calculation:** the solution calculates the three parity bits and finds the position of a wrong bit. Then it changes that bit.
- **Known limitation:** the solution does not reset its error flags after a check. After one incorrect string, it shows all strings as incorrect.

## Problem 9: Circumference

- **Input:** two points.
- **Output:** `2 * pi * d / sqrt(3)`, where `d` is the distance between the two points.

## Problem 10: Rover

- **Input:** the number of obstacles.
- **Output:** the grid, and each position of the rover.
- **Calculation:** the solution puts the obstacles at random positions in a 10 by 10 grid, but not at (0,0) or (9,9). The rover starts at (0,0) and moves one cell at a time. It tries +x first, then +y. It stops at row 9, at column 9, or after 99 moves.
- **Known limitations:**
  - When +x and +y are blocked, the code for the -x and -y moves also increases the position.
  - The code reads a grid cell before it checks the edge of the grid. At x = 0 or y = 0, this can cause an exception.
