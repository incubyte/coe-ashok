# Part 1 · Day 3 — Refactoring Legacy Code - Gilded Rose

**Date completed:** YYYY-MM-DD · **Time spent:** ~<hours>

## Success criteria

<!-- Change No to Yes or Partly only when the linked section has real evidence. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Writes characterisation tests before refactoring | No | [Characterisation tests](#characterisation-tests) |
| Refactors in small green steps | No | [Refactoring steps](#refactoring-steps) |
| Names the smell behind each change | No | [Refactoring steps](#refactoring-steps) |
| Uses AI refactoring suggestions without breaking tests | No | [AI refactoring suggestions](#ai-refactoring-suggestions) |
| Adds a feature cleanly after refactoring | No | [Conjured items](#conjured-items) |

## Key learnings

### Refactoring triggers

<!-- Your own words. Line numbers are from the original GildedRose.java. -->

| Smell | What it means to me | Where I found it (line) |
| --- | --- | --- |
| Deep nesting | | |
| Long method | | |
| High complexity | | |
| Poor names | | |
| Duplication | | |
| Feature envy | | |

### Characterisation tests and TDD

<!-- What is the difference? When do I use each one? -->

## Exercises

### Understanding the existing code

**Code and tests:** [code/gilded-rose](../code/gilded-rose)

**How to run the tests (Windows):**

```
cd code/gilded-rose
.\gradlew.bat test
```

**First run:**

<!-- Paste the real output, and say why it fails. -->

**My predictions, worked out by hand before running:**

| # | Item | sellIn, quality | My prediction | Real result |
| --- | --- | --- | --- | --- |
| 1 | Elixir | 0, 7 | | |
| 2 | Aged Brie | 0, 10 | | |
| 3 | Backstage passes | 10, 49 | | |
| 4 | Backstage passes | 0, 30 | | |
| 5 | Sulfuras | -1, 80 | | |
| 6 | Elixir | 5, 0 | | |

**What is difficult in this code:**

<!-- What would go wrong if I added Conjured to it now? -->

### Characterisation tests

<!-- Which behaviours are covered? Link the commit. It must come before the first refactoring commit. -->

### Refactoring steps

<!-- One row per commit, tests green after each one. -->

| Smell | What I changed | Commit |
| --- | --- | --- |
| | | |

### AI refactoring suggestions

| Claude Code suggested | Smell it named | Accepted? | Why | Tests green? |
| --- | --- | --- | --- | --- |
| | | | | |

### Conjured items

**My design, written before the code:**

**Test list:**

| Test commit | Code commit |
| --- | --- |
| | |

## Reflection

<!-- List the smells you found, and which ones you would have missed a month ago. -->

## AI use

<!-- Which tools, for what, and what you corrected in their output. -->

## Open questions

<!-- Real questions for your buddy or reviewer. -->

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->
