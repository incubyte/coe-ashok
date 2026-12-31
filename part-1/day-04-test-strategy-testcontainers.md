# Part 1 · Day 4 — Test Strategy - Unit vs Integration & Testcontainers

**Date completed:** 2026-12-31 · **Time spent:** ~6 hours

## Success criteria

<!-- Change No to Yes or Partly only when the linked section has real evidence. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Gives a specific answer on what unit and integration tests cover | Yes | [Test strategy](#test-strategy) |
| Tests domain rules with fast unit tests | Yes | [Enrolment rules](#enrolment-rules) |
| Tests persistence with Testcontainers | Yes | [Repository on PostgreSQL](#repository-on-postgresql) |
| Checks AI-suggested edge cases against the rules before keeping them | Yes | [AI edge cases](#ai-edge-cases) |
| Explains the design at the right level of detail | Yes | [Modular monolith](#modular-monolith) |

## Key learnings

### Test levels

I choose the test level by asking where the bug could be.

| Where the bug is | Test | Example |
| --- | --- | --- |
| The decision | Unit | A 31st student gets a seat |
| The reply | Web slice | The course is full, but the API replies 200 |
| Saving or reading | Data slice | The count includes COMPLETED students |
| Between the parts | Full backend | Each part works alone, but the app does not start |

- **Unit tests** cover the rules. They need no Spring and no database, so I can write many.
- **Integration tests** cover the connections: the web layer, the database, and the whole backend. A slice test is a small integration test for one layer.
- I test each thing at the lowest level that can prove it, and I do not repeat it higher up.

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

**Design:** one row per enrolment, not a list of courses inside each student. The database can then count the ACTIVE students and refuse duplicates.

**Seats taken are counted, not stored.** A stored number could become wrong if one update is missed.

**The last protection against duplicates:** if a student double-clicks Enrol, both requests can pass the rules before either one is saved. This index makes PostgreSQL refuse the second one, and still allows a completed course to be taken again:

```sql
create unique index if not exists one_active_enrolment
    on enrolments (course_code, student_id)
    where status = 'ACTIVE';
```

| Test | First result | After the change |
| --- | --- | --- |
| Refuses a second ACTIVE enrolment | Failed: PostgreSQL accepted both rows | Passes with the index |
| Allows a completed course to be taken again | - | Passes |
| Counts only ACTIVE students in the course | - | Passes |

**Why not H2?** H2 is a different database, so it cannot prove what PostgreSQL does. For example, PostgreSQL refused the connection because Java sent the old time zone name `Asia/Calcutta`. The tests now run in UTC, so they behave the same on every laptop.

### AI edge cases

I asked Claude Code for untested edge cases, gave it my rules, and told it not to edit any files. I compared each suggestion with the rules before deciding.

| Claude Code suggested | Decision | Why |
| --- | --- | --- |
| Already enrolled and prerequisite missing | Keep | No test covered the order of these two checks |
| COMPLETED before, and ACTIVE in the same course now | Keep | No test had two rows for the same course |
| Completed prerequisite is being retaken | Keep | A rule I had not written down: once completed, it stays completed |
| Retaking a course that is full | Reject | The seat check does not use the student's history, so the "course is full" test covers it |
| `java` and `JAVA` as course codes | Later | This is about cleaning the input, not an enrolment rule |
| A course with negative seats | Later | This should be checked when a course is created |

### Test strategy

**In short:** the rules are tested with many fast unit tests, the database with a few tests on real PostgreSQL, and the whole app with one or two tests.

| Level | What it tests here | Why at this level | Tests now |
| --- | --- | --- | --- |
| Unit | Seat limit, duplicates, prerequisites, and the order of the checks | They only compare values | 17 |
| Data slice | Refusing a duplicate, taking a course again, counting ACTIVE students | Only real PostgreSQL can prove these | 3 |
| Web slice | Status codes and messages: 400, 404, 409 | The rules are already proved, so they can be faked | 0, planned with the endpoints |
| Full backend | The app starts. Later, one complete enrolment | It proves the parts are connected | 1 |

**What I do not test twice:** a full course is tested in the unit tests only. The web test will check the reply, not the rule again.

**How I know a test is useful:** I ask which bug could get through if I deleted it. When I first added the seat check, it was before the other two checks, and all 9 tests still passed. I added two tests for the order, so this mistake is now caught.

**Known risks:**

- Two different students can take the last seat at the same moment. The index only stops the same student enrolling twice.
- The rules and the database are tested separately. They are not connected by a service yet.

### Modular monolith

**In short:** this app should stay one application, because separate services would add work without solving a problem we have.

- **One database:** enrolling needs the course, the student's enrolments and the number of ACTIVE students together. In one application, they can be read and saved in one transaction.
- **One small app:** separate services would need network calls, separate deployments and handling for when one of them is down.
- **One team:** nobody needs to release courses and enrolments separately.

**Modular** means the parts inside the application have clear jobs. The rules do not know about Spring or PostgreSQL, so I can change one part without breaking the others.

**When I would change my mind:** if one part needed to grow much more than the rest, or if a separate team owned it.

### Later ideas

- A status for a student who stops a course halfway. It would free the seat, but not count as a completed prerequisite.
- A maximum number of times a student can take the same course.
- Store the number of seats taken, if counting becomes slow or to protect the last seat.

## Reflection

Today I practised test-driven development again: a failing test first, then the code to make it pass. The most difficult part was the database design. I have designed NoSQL databases before, but this was my first SQL design. I wanted a structure that is easy to extend later, like the Open Closed Principle.

## AI use

I used AI for help with the design, code and notes. I decided the enrolment rules and reviewed each part before committing it.

## Open questions

<!-- Real questions for your buddy or reviewer. -->

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->
