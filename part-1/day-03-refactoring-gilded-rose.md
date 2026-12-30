# Part 1 · Day 3 — Refactoring Legacy Code - Gilded Rose

**Date completed:** 2026-12-30 · **Time spent:** ~5 hours

## Success criteria

<!-- Change No to Yes or Partly only when the linked section has real evidence. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Writes characterisation tests before refactoring | Yes | [Characterisation tests](#characterisation-tests) |
| Refactors in small green steps | Yes | [Refactoring steps](#refactoring-steps) |
| Names the smell behind each change | Yes | [Refactoring steps](#refactoring-steps) |
| Uses AI refactoring suggestions without breaking tests | Yes | [AI refactoring suggestions](#ai-refactoring-suggestions) |
| Adds a feature cleanly after refactoring | Yes | [Conjured items](#conjured-items) |

## Key learnings

### Refactoring triggers

A smell is a sign that working code will be hard to change. The line numbers are from the original `GildedRose.java`.

| Smell | What it means to me | Where I found it |
| --- | --- | --- |
| Deep nesting | An `if` inside an `if` inside an `if` | Line 48 is inside five `if`s |
| Long method | One method does too many jobs | `updateQuality()` has the loop and the rules of all four items |
| High complexity | Too many paths to follow for one answer | Brie's rule is spread over lines 12, 20-21, 39-40, 44 and 54-57 |
| Poor names | A name or number does not explain itself | The numbers 11, 6 and 50. `updateQuality` also changes `sellIn`, but the name does not say so |
| Duplication | The same text or check is repeated | The Sulfuras name on lines 15, 39 and 47, and the `quality < 50` check |
| Feature envy | A method uses another class's data more than its own | `GildedRose` keeps changing the fields of `Item`. We are not allowed to change `Item`, so I kept this one |

I also noticed that 7 of the 8 name checks ask "is it **not** this item?", which makes the code hard to read.

### Characterisation tests and TDD

| | Characterisation test | TDD test |
| --- | --- | --- |
| Describes | What the code does now | What the code should do |
| First run | Passes | Fails |
| I used it for | The four existing items | Conjured items |

## Exercises

### Understanding the existing code

**Code and tests:** [code/gilded-rose](../code/gilded-rose)

**How to run the tests (Windows):**

```
cd code/gilded-rose
.\gradlew.bat test
```

**My approach:** I spent about the first two hours understanding the business rules before changing any code. I worked out each item by hand, one night at a time. After that, the coding was much easier.

**What the program does:** at the end of each day, it makes every item one day older. `sellIn` is the number of days left to sell the item, and `quality` is its value. It does not count stock.

**My predictions before running the tests:** I worked out 17 expected results by hand, and 14 were right the first time. These are eight of them:

| Item | sellIn, quality | I expected (quality) | Real result | |
| --- | --- | --- | --- | --- |
| Aged Brie | 1, 10 | 11 | 11 | Right |
| Aged Brie | 0, 10 | 12 | 12 | Right |
| Aged Brie | -1, 49 | 50 | 50 | Right |
| Backstage passes | 11, 20 | 21 | 21 | Right |
| Backstage passes | 10, 20 | 22 | 22 | Right |
| Backstage passes | 5, 49 | 50 | 50 | Right |
| Sulfuras | 0, 80 | 80 | 80 | Right |
| Backstage passes | 1, 20 | 0 | 23 | Different: at 0 days left, the concert is not over yet |

The other two differences were milk rows close to the sell date. All three were at the point where a rule changes, so I made sure the tests cover both sides of it.

**What is difficult in this code:**

- Tickets check `sellIn` before the day passes, but the sell date is checked after it. If I moved the `sellIn` line, the ticket results would change.
- An expired ticket first gains 3, and then `quality - quality` sets it to 0. The result is right, but the work is wasted.
- Brie gains 2 after its sell date. The requirements do not say this clearly. I found it by reading the code.
- To add Conjured here, I would have to change the same nested conditions that ordinary items use, and I could break them.

### Characterisation tests

I wrote 18 test rows for the existing items before changing the code. ([`eea018e`](https://github.com/incubyte/coe-ashok/commit/eea018e)) They check both sides of every limit, such as 11 and 10 days, 6 and 5 days, and the values around 0 and 50.

**Checking that the tests catch mistakes:** I changed `< 11` to `< 12` on purpose. Only the row at 11 days failed:

```
[10] "Backstage passes to a TAFKAL80ETC concert", "11", "20", "10", "21" FAILED
```

A test at 15 or 8 days would have missed it. I then restored the code.

### Refactoring steps

I ran the tests before every commit, and they were green.

| Smell | What I changed | Commit |
| --- | --- | --- |
| Duplication | Item names became constants | [`d54fb94`](https://github.com/incubyte/coe-ashok/commit/d54fb94) |
| Long method | Moved the rules for one item into `updateItem` | [`49d67d7`](https://github.com/incubyte/coe-ashok/commit/49d67d7) |
| Deep nesting | One check for Sulfuras at the start, then `return` | [`af41aec`](https://github.com/incubyte/coe-ashok/commit/af41aec) |
| High complexity | Brie has its own method | [`31a2502`](https://github.com/incubyte/coe-ashok/commit/31a2502) |
| High complexity | Backstage passes have their own method | [`31bf88e`](https://github.com/incubyte/coe-ashok/commit/31bf88e) |
| Deep nesting | Ordinary items have their own method, and the nested block is removed | [`3f2429e`](https://github.com/incubyte/coe-ashok/commit/3f2429e) |
| Poor names | Named the numbers 50, 10 and 5 | [`859b61a`](https://github.com/incubyte/coe-ashok/commit/859b61a) |
| Duplication | The quality limits are in `increaseQuality` and `decreaseQuality` | [`f818204`](https://github.com/incubyte/coe-ashok/commit/f818204) |
| Duplication | Ordinary and Conjured items share `degradeItem` | [`6bd392f`](https://github.com/incubyte/coe-ashok/commit/6bd392f) |
| Duplication | Named the sell date check `isPastSellByDate` | [`e0f4f53`](https://github.com/incubyte/coe-ashok/commit/e0f4f53) |

**The tests helped during the work:** while extracting `updateAgedBrie`, the four Brie tests failed because `sellIn` was not being reduced. The other 14 passed, so the cause was quick to find, and it was fixed before committing.

**A naming decision:** the first names for the ticket days were `FASTER_INCREASE_DAYS` and `FASTEST_INCREASE_DAYS`. I added `TICKET` to both, because these days belong only to tickets, while `MAX_QUALITY` is shared.

### AI refactoring suggestions

I asked Claude Code for the next two refactorings and told it not to edit any files.

| Claude Code suggested | Smell it named | Accepted? | Why | Tests green? |
| --- | --- | --- | --- | --- |
| Extract `increaseQuality` and `decreaseQuality` | Duplication | Yes | The limit check was written seven times. Now nobody can forget it when adding a rule | Yes |
| Extract `isPastSellByDate` | Duplication | Yes | The date rule is in one place, so `< 0` and `<= 0` cannot be mixed up | Yes |

It also found a gap in my tests: no Brie or milk row started outside the 0 to 50 limits, such as Brie at 60. I added two rows before the refactoring. ([`79dcb19`](https://github.com/incubyte/coe-ashok/commit/79dcb19))

### Conjured items

**The rule:** Conjured items lose quality twice as fast as ordinary items.

| | Ordinary | Conjured |
| --- | --- | --- |
| Before the sell date | 1 | 2 |
| After the sell date | 2 | 4 |

**My design:** take the ordinary loss and multiply it by 2, so the code says the same thing as the rule:

```java
private static final int ORDINARY_DAILY_LOSS = 1;
private static final int CONJURED_DAILY_LOSS = ORDINARY_DAILY_LOSS * 2;
```

If the ordinary loss changes, Conjured follows it. I first made the tests pass with simple code, then changed it to this design while they were green.

| What I added | Test commit | Code commit |
| --- | --- | --- |
| Loses 2 before the sell date | [`e2e087d`](https://github.com/incubyte/coe-ashok/commit/e2e087d) | [`735e253`](https://github.com/incubyte/coe-ashok/commit/735e253) |
| Loses 4 after the sell date | [`9742d31`](https://github.com/incubyte/coe-ashok/commit/9742d31) | [`a139e07`](https://github.com/incubyte/coe-ashok/commit/a139e07) |
| Never goes below 0 | [`3276ee8`](https://github.com/incubyte/coe-ashok/commit/3276ee8) | Already worked, because the limit is in `decreaseQuality` |

**Was it a clean addition?** Yes. The rules for the four existing items did not change when I added Conjured. I only added a new check and a new method.

**An assumption:** the requirements say "Conjured items", so any name that starts with "Conjured" is included, not only "Conjured Mana Cake".

**Final test results:** 24 tests, 0 failures, 0 skipped.

## Reflection

I understood the rules and planned the design first, so the coding was easy and Conjured was simple to add. The smells I found were deep nesting, long method, high complexity, poor names, duplication and feature envy. A month ago, I would have missed duplication and poor names.

## AI use

I used Claude and Claude Code for the setup and to understand the code and requirements quickly. Claude also typed some refactorings from my design and drafted these notes, which I reviewed and corrected.

## Open questions

<!-- Real questions for your buddy or reviewer. -->

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->
