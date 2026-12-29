# Part 1 · Day 2 — OOP Design - Open Closed Principle & Polymorphism

**Date completed:** YYYY-MM-DD · **Time spent:** ~<hours>

## Success criteria

<!-- Change No to Yes or Partly only when the linked section has real evidence. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Explains OCP with a concrete example of their own | Yes | [Open Closed Principle](#open-closed-principle) · [My own OCP example](#my-own-ocp-example) |
| Adds new behaviour through new classes without editing existing logic | No | [Theatrical Players kata](#theatrical-players-kata) · [code](../code/theatrical-players) |
| Knows when a conditional is simpler than polymorphism | Yes | [When a plain switch is fine](#when-a-plain-switch-is-fine) |
| Compares own design with an AI design critically | No | [My design and the AI design](#my-design-and-the-ai-design) |
| Explains the trade-off in two minutes | No | [Two-minute talk](#two-minute-talk) |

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

<!-- TODO: What the kata is, in one or two lines. -->

**Code and tests:** [code/theatrical-players](../code/theatrical-players)

**How to run the tests (Windows):**

```
cd code/theatrical-players
.\gradlew.bat test
```

**First run:** <!-- TODO: What failed, why, and how you fixed it. Then paste the real passing output. -->

**Refactoring:** <!-- TODO: Where was the type code checked? Where is your extension point now? -->

**New behaviour:** <!-- TODO: HTML output, history and pastoral. Which classes did you add? Did any existing code have to change? Paste the final test output. -->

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

<!-- TODO: Where did you and BEE each put the extension points? -->

- **One idea worth keeping:** <!-- TODO, with the reason -->
- **One idea I would reject:** <!-- TODO, with the reason -->

### Two-minute talk

<!-- TODO: When would you not apply OCP? -->

- **Practice time:** <!-- TODO -->

## Reflection

<!-- 3 to 6 sentences of your own. What was new? What would you do differently? How does it connect to your past work? -->

## AI use

<!-- Yours to write: which tools, for what, and what you corrected in their output. Mention that Claude made this file's structure and explained the topics. -->

## Open questions

<!-- Real questions for your buddy or reviewer. -->

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->