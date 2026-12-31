# Part 1 · Day 4 — Test Strategy - Unit vs Integration & Testcontainers

**Date completed:** YYYY-MM-DD · **Time spent:** ~<hours>

## Success criteria

<!-- Change No to Yes or Partly only when the linked section has real evidence. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Gives a specific answer on what unit and integration tests cover | No | [Test strategy](#test-strategy) |
| Tests domain rules with fast unit tests | No | [Enrolment rules](#enrolment-rules) |
| Tests persistence with Testcontainers | No | [Repository on PostgreSQL](#repository-on-postgresql) |
| Checks AI-suggested edge cases against the rules before keeping them | No | [AI edge cases](#ai-edge-cases) |
| Explains the design at the right level of detail | No | [Modular monolith](#modular-monolith) |

## Key learnings

### Test levels

<!-- Unit, web slice, data slice and full backend: which bug does each one catch? -->

## Exercises

**Code and tests:** [code/course-enrolment](../code/course-enrolment)

### Enrolment rules

The rules are checked in this order, so the student sees the most useful message first.

| Order | Rule | My decision |
| --- | --- | --- |
| 1 | Duplicate enrolment | No two ACTIVE enrolments in the same course. A student can take it again after COMPLETED |
| 2 | Prerequisite | The earlier course must be COMPLETED. ACTIVE is not enough |
| 3 | Seat limit | Only ACTIVE students use a seat |

**Test cases, written before the code:**

| # | Case | Expected |
| --- | --- | --- |
| 1 | Student has never taken Java | Accept |
| 2 | Student is ACTIVE in Java | Reject: already enrolled |
| 3 | Student has COMPLETED Java and wants it again | Accept |
| 4 | Java needs no earlier course | Accept |
| 5 | Spring Boot needs Java, and Java is COMPLETED | Accept |
| 6 | Spring Boot needs Java, and Java is ACTIVE | Reject: prerequisite not completed |
| 7 | Spring Boot needs Java, and Java was never taken | Reject: prerequisite not completed |
| 8 | Java is full, and the student is ACTIVE in it | Reject: already enrolled |
| 9 | 30 seats, 0 ACTIVE students | Accept |
| 10 | 30 seats, 29 ACTIVE students | Accept |
| 11 | 30 seats, 30 ACTIVE students | Reject: course full |
| 12 | 30 seats, 29 ACTIVE and 5 COMPLETED students | Accept |

### Repository on PostgreSQL

<!-- What the Testcontainers test proves, and why not H2. -->

### AI edge cases

| Claude Code suggested | Keep or reject? | Why |
| --- | --- | --- |

### Test strategy

<!-- One page: which test lives at which level, and why. -->

### Modular monolith

<!-- Two-minute talk: why this app does not need separate services. -->

### Later ideas

<!-- Good ideas that are not part of today's planner. -->

## Reflection

<!-- 3 to 6 sentences of your own. -->

## AI use

<!-- Yours to write: which tools, for what, and what you corrected in their output. -->

## Open questions

<!-- Real questions for your buddy or reviewer. -->

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->
