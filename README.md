# Basics Scala

A collection of programming problems solved in Scala for learning purposes.

## Overview

This repository contains various coding problems implemented in Scala. Each problem is organized in its own directory with a `.scala` source file and compiled executables.

## Project Structure

Each problem has its own folder containing:
- `[problem_name].scala` - The source code
- Compiled `.class` files (generated)

```
basics_scala/
├── two_sum/
│   └── two_sum.scala
├── add_two_nums/
│   └── add_two_nums.scala
└── README.md
```

## Requirements

- Scala 3.x (or Scala 2.13.x)
- Java 8+ (Java 11+ recommended for Scala 3)

## Running Problems

To compile and run a problem:

```bash
cd [problem_name]
scalac [problem_name].scala
scala Solution
```

For example:

```bash
cd two_sum
scalac two_sum.scala
scala Solution
```

## Notes

- All solutions use Scala 3 syntax (e.g., `boundary`/`break` instead of `return`)
- Each solution includes test cases in the `main` method
- Compiled files (`.class`, `.tasty`) are gitignored

