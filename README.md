# Palindrome Checker

![CI](https://github.com/Jabezlin-hub/PalindromeCheckerApp/actions/workflows/ci.yml/badge.svg)

A small Java console app that checks whether text reads the same forwards and backwards.
It reports two results for every input:

- **Exact match**: every character must match, including case, spaces and punctuation.
- **Ignoring case/symbols**: letters and digits only, so `A man, a plan, a canal: Panama` counts.

Both checks use a two-pointer scan: O(n) time and O(1) extra space, with no reversed copy of the string.

## Run

Requires JDK 17 or newer.

```bash
mkdir -p out
javac -d out PalindromeChecker/src/*.java
java -cp out PalindromeCheckerApp
```

Example:

```
Input : A man, a plan, a canal: Panama
Exact match?          : false
Ignoring case/symbols : true
Execution Time        : 4200 ns
```

## Test

The tests have no dependencies and run in CI on every push:

```bash
javac -d out PalindromeChecker/src/*.java PalindromeChecker/test/*.java
java -cp out PalindromeCheckerTest
```

## Structure

```
PalindromeChecker/
  src/PalindromeChecker.java      # logic (strict and phrase checks)
  src/PalindromeCheckerApp.java   # console interface
  test/PalindromeCheckerTest.java # tests
```
