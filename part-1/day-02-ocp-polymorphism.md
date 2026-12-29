# Part 1 · Day 2 — OOP Design - Open Closed Principle & Polymorphism

**Date completed:** 2026-12-29 · **Time spent:** ~8 hours

## Success criteria

<!-- Change No to Yes or Partly only when the linked section has real evidence. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Explains OCP with a concrete example of their own | Yes | [Open Closed Principle](#open-closed-principle) · [My own OCP example](#my-own-ocp-example) |
| Adds new behaviour through new classes without editing existing logic | Yes | [Theatrical Players kata](#theatrical-players-kata) · [code](../code/theatrical-players) |
| Knows when a conditional is simpler than polymorphism | Yes | [When a plain switch is fine](#when-a-plain-switch-is-fine) |
| Compares own design with an AI design critically | Yes | [My design and the AI design](#my-design-and-the-ai-design) |
| Explains the trade-off in two minutes | Partly | [Two-minute talk](#two-minute-talk) |

## Key learnings

### Open Closed Principle

Bertrand Meyer created the Open Closed Principle, and Uncle Bob (Robert C. Martin) made it popular.

- **Open** means open for extension: I can add a new feature.
- **Closed** means closed for modification: I don't change the existing code that already works.

This matters in production. If I change code that is already working there, I have to test all the existing scenarios again, and I could break one of them. If I add the new feature as new code, the old scenarios stay as they are.

A plugin is a good example. When I install the Claude Code plugin in VS Code, VS Code itself does not change, and my other plugins are not affected.

My own example is in [My own OCP example](#my-own-ocp-example).

### Replace Type Code with classes

A type code is a label that says what kind of thing something is, like "ADD" or "SUBTRACT" in a calculator. Other code has to check the label to decide what to do.

A text label is risky. In my past work, a string was copied with an extra space inside it. Java accepted it because it was still a valid string, so the problem was very hard to find. I replaced the strings with an enum, and the switch worked correctly, because Java only accepts the values defined in the enum.

An enum is enough when only the label is the problem. When each type also has its own logic, a class for each type is better.

### Replace Conditional with Polymorphism

Each branch of the switch moves into its own class. The calling code makes the same call, and each class does it in its own way.

```java
interface Operation { int calculate(int a, int b); }
class Add implements Operation { public int calculate(int a, int b) { return a + b; } }
class Multiply implements Operation { public int calculate(int a, int b) { return a * b; } }
```

To add multiply, I create only the `Multiply` class. The `Add` class does not change.

### When a plain switch is fine

I keep a plain switch when it matches a few fixed values, each case is short, and new cases are rare. For example, a small calculator with only add and subtract is simpler as a switch, and so was my enum fix.

I use classes when new types keep coming, each type has bigger logic, or the same check is repeated in many places.

## Exercises

### Theatrical Players kata

The kata is a small Java program that prints a bill for a theatre customer. Each kind of play has its own price and credits rule. The goal is to make a new kind of play easy to add.

**Code and tests:** [code/theatrical-players](../code/theatrical-players)

**How to run the tests (Windows):**

```
cd code/theatrical-players
.\gradlew.bat test
```

**First run:** The build failed because the kata asked for Java 22 and I have JDK 21 (`Cannot find a Java installation on your machine matching: {languageVersion=22...}`). I changed the version to 21 in `build.gradle`, and the original tests passed:

```
StatementPrinterTests > exampleStatement() PASSED
StatementPrinterTests > statementWithNewPlayTypes() PASSED

BUILD SUCCESSFUL in 7s
```

**Refactoring:** The type code was `play.type`. `StatementPrinter` checked it in two places: the `switch` for the price and an `if` for the extra comedy credits.

- I moved each rule into its own class, `Tragedy` and `Comedy`, behind the `PlayType` interface. The shared credits rule is a `default` method in the interface. ([`23cf1f3`](https://github.com/incubyte/coe-ashok/commit/23cf1f3))
- `PlayTypes` is now the only place that connects the text, such as "comedy", to a class. ([`c64a2a9`](https://github.com/incubyte/coe-ashok/commit/c64a2a9))
- The existing tests did not change and stayed green, so the bill is still the same.

Two things I noticed:

- A comment in the original code said "every ten comedy attendees", but the code divides by 5. The approved bill matches the code, so the comment was wrong.
- My first `Comedy` class returned only the extra credits and missed the shared rule. For 35 seats it gave 7 instead of 12. Claude pointed it out when reviewing my code, and I fixed it by calling the shared rule and adding the extra.

**New behaviour:** I added each one test first, so the test commit comes before the code commit.

| What I added | Test commit | Code commit |
| --- | --- | --- |
| `History` | [`d5b4c13`](https://github.com/incubyte/coe-ashok/commit/d5b4c13) | [`2896cfc`](https://github.com/incubyte/coe-ashok/commit/2896cfc) |
| `Pastoral` | [`b7210a3`](https://github.com/incubyte/coe-ashok/commit/b7210a3) | [`378972c`](https://github.com/incubyte/coe-ashok/commit/378972c) |
| Both types on the bill | [`f81dcda`](https://github.com/incubyte/coe-ashok/commit/f81dcda) | [`8232e0a`](https://github.com/incubyte/coe-ashok/commit/8232e0a) |
| HTML output | [`f8bea3a`](https://github.com/incubyte/coe-ashok/commit/f8bea3a) | [`7f11188`](https://github.com/incubyte/coe-ashok/commit/7f11188) |

The kata does not give prices for the new types, so these are assumptions:

| Type | Base price | Extra | Credits |
| --- | --- | --- | --- |
| History | $350 | $8 for each seat above 25 | Shared rule |
| Pastoral | $320 | $6 for each seat above 20 | Shared rule, plus 1 for every 10 seats |

**Did existing code change?**

- For history and pastoral, I only added two lines in `PlayTypes` to register them. The price rules and the printer did not change.
- Before adding HTML, I moved the calculation out of `StatementPrinter` into `StatementCalculator`, so the text and HTML printers use the same numbers. ([`9896d6d`](https://github.com/incubyte/coe-ashok/commit/9896d6d)) After that, `HtmlStatementPrinter` was only a new class.
- I updated the old test `statementWithNewPlayTypes`. It expected an error for history, but history is now supported, so it checks the real bill. I added `unknownPlayTypeGivesAnError` to keep the check for unknown types.

**Final test results:** 10 tests, 0 failures, 0 skipped.

| Test class | Tests | Failures |
| --- | --- | --- |
| `HistoryTest` | 3 | 0 |
| `PastoralTest` | 3 | 0 |
| `StatementPrinterTests` | 3 | 0 |
| `HtmlStatementPrinterTests` | 1 | 0 |

### My own OCP example

**What I faced**

In my past work, when a client changed a requirement, we could not change only the new part. The code was tightly coupled, so we also had to change the dependent code that was already finished. If it had been loosely coupled, with each part depending on a common interface, we could have added more of the new requirements without touching the finished work.

**A simple example of the same idea, using report exports**

```java
interface ReportExporter { String export(String data); }
class PdfExporter implements ReportExporter { public String export(String data) { return "PDF: " + data; } }
class ExcelExporter implements ReportExporter { public String export(String data) { return "Excel: " + data; } }

ReportExporter exporter = new PdfExporter();
exporter.export("Sales");
```

- **What changes often:** the export formats. Today it is PDF and Excel, tomorrow it could be CSV.
- **What stays the same:** the code that asks for the export.
- **Extension point:** the `ReportExporter` interface. For CSV, I add a new `CsvExporter` class and don't edit the PDF or Excel classes.

**What I learned**

OCP reduces the work of rewriting existing and dependent code. If a change to the existing code is necessary, we can still make it. If not, we should leave it alone and add new code. When I work on existing code, I will also look for small refactorings that make it simpler, and run the tests to check that the behaviour is the same.

### My design and the AI design

**My design (written before I saw BEE's solution)**

At first, one class did everything: it checked the play type, calculated the price and credits, and wrote the text.

- **Extension point 1, play types:** the `PlayType` interface. For a new type, I create a new class and register it with one line in `PlayTypes`. The existing play classes and the printers do not change.
- **Extension point 2, output formats:** `StatementCalculator` returns the bill as data in `Statement`. For a new format such as PDF, I create a new printer class. The calculation does not change.
- **What I would improve:** all classes are in one package. That is enough for this small kata, but in a bigger project I would separate the play types, the data and the printers.

**BEE's design**

I ran `/bee:sdd` on the original kata in a separate folder with the same price rules. BEE made `Play` an abstract class with one subclass per type, such as `new Tragedy("Hamlet")`. The text and HTML outputs are two methods in `StatementPrinter`.

**What BEE produced:** 8 Java files and 39 tests, with 0 failures. This is the main part of its design:

```java
public abstract class Play {
    public String name;
    public abstract int amountFor(int audience);
    public int creditsFor(int audience) { return Math.max(audience - 30, 0); }
}

public class History extends Play {
    public int amountFor(int audience) { return 35000 + 800 * Math.max(audience - 25, 0); }
}
```

(Constructors are left out to keep it short.)

**Comparison**

| | My design | BEE's design | Better here | Why |
| --- | --- | --- | --- | --- |
| Play types | `PlayType` interface | Abstract `Play` class with subclasses | Equal | Both use polymorphism |
| To add a play type | New class and one line in `PlayTypes` | Only a new class | BEE | No existing file changes |
| Type that comes as text | `PlayTypes` turns it into a class | Needs a mapping somewhere | Mine | Data from a database or an API is text |
| To add a format such as PDF | Only a new class | Edit `StatementPrinter` | Mine | The existing printer stays closed |
| Calculation | Once, in `StatementCalculator` | Separate loops for the rows, the total and the credits | Mine | A change is made in one place |
| HTML escaping | No | Yes | BEE | Special characters cannot break the page |
| Tests | 10 | 39 | BEE | It checks both sides of every price limit |
| Java files | 14 | 8 | BEE | Less to read for a small kata |

- **One idea worth keeping:** the spec and the tests at the price limits. BEE wrote the expected results in a spec first, then tested both sides of each limit, such as 30 and 31 seats. I did not test the limits for tragedy and comedy. I also like the abstract `Play` class, because a new type needs only one new class.
- **One idea I would reject:** the calculation inside `StatementPrinter`. It loops again for the rows, the total and the credits, and it works out each price twice. If the calculation is separate, I can change it without touching the printing.

**My conclusion:** neither design is better in everything. I would combine them: my separate calculation and printers, with BEE's limit tests and HTML escaping. My HTML does not escape special characters yet, so a name like "Smith & Sons <Ltd>" could break the page.

### Two-minute talk

**When I would not apply OCP**

- **Small and stable code:** a few fixed values and short cases. A plain switch is easier to read.
- **No sign of change:** I don't add an interface for a change that nobody has asked for.
- **Bug fixes:** if the existing code is wrong, I should change it.

**The trade-off:** OCP makes new types safe to add, but it means more files to read. My design has 14 Java files, and BEE's has 8. I use OCP where I know the code will keep changing.

- **Practice time:** not timed yet. I will present it in the CoE call.

## Reflection

I already knew polymorphism, but type codes and katas were new to me. In my past work, one changed requirement meant changing code that was already finished, because it was tightly coupled. In this kata I saw how a common interface and separate classes avoid that. I also learned to keep the calculation separate from the printing, which made the HTML output easy to add. A few times I copied code and missed a value that had to change, so next time I will review every line before I run or push it.

## AI use

I used Claude to learn the topics, review my code, suggest parts of the structure and draft these notes from what I explained. I used BEE for the design comparison.

## Open questions

- When play types come from a database or an API as text, where do our projects usually keep the mapping from text to class?

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->
