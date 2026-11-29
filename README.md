# Advent of Code 2026

Java scaffolding for running Advent of Code solutions. Each `PuzzleDayN` extends `Puzzle` and returns answers from `part1()` and `part2()`; the runner prints them.

## Setup

Install JDK 21. Use the included Gradle wrapper; no separate Gradle installation is needed.

From the repository root, create your local configuration:

```shell
cp config.example.yaml config.yaml
```

Edit `config.yaml`:

```yaml
session: YOUR_ADVENT_OF_CODE_SESSION_COOKIE
directory: input
urlTemplate: https://adventofcode.com/2026/day/%s/input
```

Set `session` to the value of your Advent of Code browser session cookie. `config.yaml` is ignored by Git. The `%s` in `urlTemplate` is replaced with the day number.

## Run solutions

Run these commands from the repository root.

Run both parts of Day 1:

```shell
./gradlew run --args="1"
```

Run all registered days in order:

```shell
./gradlew run
```

Days 1–12 are currently registered. Parts without a solution print an unimplemented message.

## Use sample input

Paste an example into the shared `sample.txt` file at the repository root, then run:

```shell
./gradlew run --args="1 --sample"
```

To run all registered days with the same sample:

```shell
./gradlew run --args="--sample"
```

With `--sample`, calls to `InputUtil.getInput(day)` read `sample.txt` for every day and skip downloading. The file starts empty, which produces an empty list of lines. `config.yaml` is still required in sample mode, but its session cookie is not used for input loading.

## Input files

Each day's implementation decides when to load input by calling `inputUtil.getInput("1")`, for example. Starting the runner alone does not download input.

Normal input loading reuses `dayN.txt` in the configured directory, or downloads it if missing. Only HTTP 200 responses are saved. With `directory: input`, Gradle runs store these files under `app/input/`, which is ignored by Git. Relative input paths are resolved against the process working directory.

The app searches the working directory and its parents for `config.yaml` and, in sample mode, `sample.txt`.

## Tests

```shell
./gradlew test
```

On Windows, use `gradlew.bat` in place of `./gradlew` and copy the example configuration using your shell or file manager.
