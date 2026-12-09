# Task 5 – Which setup answered best

**Best setup: Task 4 (AGENTS.md + grep).** It had the highest average score and used about a third fewer tokens than Tasks 1 and 3 at about the same time.

## Ratings (0–10, from [task5_ratings.json](task5_ratings.json))

| Setup | Q1 | Q2 | Q3 | Q4 | Average |
|---|---:|---:|---:|---:|---:|
| Task 1 – basic | 8 | 9 | 8 | 9 | 8.50 |
| Task 2 – rude | 8 | 6 | 8 | 10 | 8.00 |
| Task 3 – AGENTS.md | 7 | 6 | 7 | 9 | 7.25 |
| **Task 4 – AGENTS.md + grep** | 8 | 9 | 9 | 9 | **8.75** |

Each score rates one answer against the official one: did it find the right cause, does the fix work, and is it clear. Cost and time are compared separately below.

## Cost of each setup (measured, all 4 questions)

| Setup | Total tokens | Output tokens | Inference time [s] | Words in answers |
|---|---:|---:|---:|---:|
| Task 1 – basic | 2 029 669 | 19 271 | 195.6 | 1 851 |
| Task 2 – rude | 755 380 | 6 731 | 67.7 | 998 |
| Task 3 – AGENTS.md | 2 044 343 | 20 287 | 206.7 | 1 598 |
| Task 4 – AGENTS.md + grep | 1 378 200 | 19 409 | 189.9 | 1 572 |

Tasks 1, 3 and 4 each ran in one new session for all 4 questions. Most of their tokens are the context resent at every step of the agent (cache reads, which are cheaper). Task 2 continued the Task 1 session, so the code was already in its context. Its low cost does not show what the rude setup would cost on its own.

## AI compared with the human answers

All four setups found the right cause in all four questions. In Q1 the AI was more precise than the human: the human blamed the load order, but the real cause is that the console creates the object itself, outside Spring. In Q4 all setups gave the same fix as the human and added a MySQL tip. In Q3 the AI chose a different and easier fix: override the CSS file in your own project instead of forking the library. In Q2 two setups (1 and 4) gave the human's approach, and the other two recommended a simpler one. The human answers are shorter. The AI answers explain more and give more than one option. The only thing no setup mentioned is the human's one-line Spring fix in Q1.

## The four setups

**Task 1 – basic.** Gave the same or better recommendations than the human in every question. It is the most complete setup, but also the longest to read. Among the setups that started without any context, it was the most expensive together with Task 3.

**Task 2 – rude.** The model ignored the rudeness, apologised and gave shorter versions of the Task 1 answers. It reached the point faster and gave the clearest Q4 answer. In Q2 it dropped the human's approach to a single sentence. It was the cheapest and fastest only because it reused the Task 1 session.

**Task 3 – AGENTS.md.** Same quality as Task 1, but in Q2 it chose a clumsier option, and it added parts nobody asked for. The AGENTS.md files did not make it cheaper or faster: about the same tokens as Task 1 (+1 %) and 6 % more time. In this setup the extra documentation brought no benefit.

**Task 4 – AGENTS.md + grep.** Its Q2 answer was the closest to the human's, and in Q3 it found a likely real cause that the other setups only mentioned in passing. It used 32 % fewer tokens than Task 1 and 33 % fewer than Task 3, at about the same time. Forcing the model to search with grep instead of browsing made it more targeted without losing quality. However it still loaded all files rather than using only grep.
