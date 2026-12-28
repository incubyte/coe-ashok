# Part 1 · Day 1 — Incubyte Culture & Feedback & AI Setup

**Date completed:** YYYY-MM-DD · **Time spent:** ~<hours>

## Success criteria

<!-- A row with no evidence counts as not done, so write Partly or No where that's true. Link each row to a section below. -->

| Criterion (copied from the planner) | Done? | Evidence (link or section below) |
| --- | --- | --- |
| Explains Incubyte values and the pod model with examples | Yes | [Values and the pod model](#values-and-the-pod-model) || Explains how feedback is given and received at Incubyte | | |
| Explains how feedback is given and received at Incubyte | Yes | [Giving and receiving feedback](#giving-and-receiving-feedback) |
| Names the five DORA metrics | Yes | [The five DORA metrics](#the-five-dora-metrics) |
| Has Claude Code with BEE and Learn working | Yes | [Setup](#setup) |
| Keeps the share to three minutes | Yes | [Three-minute share](#three-minute-share) |
## Key learnings

<!-- Short notes in your own words, with your own examples. -->
### Values and the pod model

**Relentless Pursuit of Quality with Pragmatism:** Build it well, but still deliver it. If a feature is due on Friday and only 70% is ready, I would release the finished, tested part, as long as the rest is not a showstopper. I would tell the stakeholders early and agree to move the other 30% to next week. Pushing untested work on Friday can break things over the weekend and cause a lot of frustration.

**Extreme Ownership:** Treat the product as if it were my own. It is more than creating and closing tickets. If I am working on a piece of code, I am responsible for it, even if someone else wrote it. In my past work, I took full ownership of the code I was given instead of depending on another person, and I want to do the same here.

**Proactive Collaboration:** Work across teams, not only inside my own. If a teammate doesn't know something that I know, I will help them. I have not worked with DevOps before, so I want to talk to the DevOps and platform engineers and learn how our software is built and released.

**Active Pursuit of Mastery:** Keep getting better and share what I learn. Reading the documentation alone might take a day, but a teammate who already knows the topic can explain it in about an hour. So I will ask people with experience, and when I learn something new, I will share it with others too.

**Give, Invite, and Act on Feedback:** Accepting criticism is not easy, but it shows me what I cannot see myself. When I help someone or finish a piece of work, I will ask for feedback and use it to improve.

**Create Ecstatic Customers:** This connects to Extreme Ownership, because I care about the result and not only the ticket. If a client asks for something, I would first ask what they need it for, and suggest a simpler way if there is one.

**The pod model:** An independent pod is a small team, usually 6 to 8 people, that has all the skills it needs and owns the work from start to finish.

- **Working in public:** If I am blocked by a database issue, I will post it in the team channel instead of messaging one friend. If that friend doesn't know the answer, I would have to ask again, but in the channel the whole team can help.
- **Making decisions:** To choose between two libraries, the people closest to the work compare the pros and cons, such as features, updates and support. They ask for advice, decide based on the requirement, then write down the reason and share it.
- **Offering ideas:** A pod does not wait for the client to assign every ticket. If a client asks for a simple search on a long list, I could suggest filters by type or category, and agree on it with them before building it.

### Giving and receiving feedback

At Incubyte, feedback goes in every direction: teammates, leads and clients. It should be timely, specific and respectful, and about the work, not the person.

**Giving feedback:** First I check that I am calm and that I want to help. I ask permission and talk privately if it is difficult. Then I use SBIN. For example, to a teammate who writes very short commit messages:

- **Situation:** "When I was reading the commit history yesterday,
- **Behaviour:** I saw a few messages that only said 'issue fixed'.
- **Impact:** I had to open each commit to understand what changed.
- **Next:** Could we add one line about what changed and why?"

I also try to think like a non-technical person, so that my words are easy to understand.

**Receiving feedback:** I listen, do not defend myself, ask questions only to understand, and say thank you. I do not promise a change immediately. I think about it first, then act. Two examples from my past work:

- My commit messages were only two or three words, like "issue fixed". After feedback, I started writing what I changed in detail.
- Early in my career, I was told to think, not only read. Now I don't stop at "it is working". I also ask why, what, where and when.
### The five DORA metrics

The DORA metrics show how fast a team delivers and how stable its releases are.

**Speed**

- **Change lead time:** the time from commit to production. If I commit on Monday and it goes live on Thursday, it is 3 days. A long gap can mean that work is waiting for review, testing or release.
- **Deployment frequency:** how often we deploy, for example twice a week. Frequent deployments usually mean small changes.
- **Failed deployment recovery time:** how fast we recover from a bad release. If it breaks at 2:00 and works again at 2:30, it is 30 minutes.

**Stability**

- **Change fail rate:** the share of deployments that broke something. If 2 of 20 were rolled back, it is 10%. A high number means problems are getting past our tests and reviews.
- **Deployment rework rate:** the share of deployments that were unplanned repairs after a production incident. If 3 of 20 were repairs, it is 15%. A high number means we spend time fixing instead of building.

The last two are connected: when more releases break, we usually need more repair deployments.

**My view:** Deploying often is good, but not if many releases break. A team with 100 deployments and a 50% fail rate has 50 failures. A team with 50 deployments and a 10% fail rate has only 5, with almost the same number of good releases. So I would first improve the tests and reviews and keep each change small, then deploy more often.
## Exercises

### Setup

Before installing anything, I checked which tools were already on my laptop by running their version commands. None of them were there, so I installed JDK 21, Node 24, Angular CLI 21, Docker, IntelliJ IDEA and Claude Code, and added the BEE and Learn plugins. I followed the steps with Claude's help.

BEE is for spec-driven development: it works out what to build before writing the code. Learn asks what I want to learn and build, then guides me. I ran a command from each one and both replied, as the screenshots show.

![BEE and Learn installed](assets/claude-plugins-installed.png)

![Learn running](assets/learn-plugin-running.png)

![BEE running](assets/bee-plugin-running.png)

### Three-minute share

- **Keep:** full ownership of the code, even if I did not write it, and continuous refactoring.
- **Change:** releasing only after all phases are finished. I would release a small working part first and get feedback.

## Reflection

I had used many of these practices before without knowing their names. The pod model and SBIN (Situation, Behaviour, Impact, Next) were new to me. In my past work on an ERP product, we released only after all ten phases were finished. The client then changed the requirements, sometimes so much that the architecture had to change, so we had a lot of rework. Now I see that smaller releases and earlier feedback could have reduced it. When a problem looks huge, I try to see it as easy first, because that helps me understand it. From now on, I will use the values, feedback and DORA metrics in my daily work.

## AI use

I used Claude to set up my tools, understand the topics in simple words, and draft and correct parts of these notes and my commit messages. I checked the output and got two mistakes fixed: the pod model was under the wrong heading, and the feedback articles were missing.

## Open questions

<!-- Real questions for your buddy or reviewer. -->

## Changes after review

<!-- One line per change, such as: - YYYY-MM-DD: what you changed and why -->
