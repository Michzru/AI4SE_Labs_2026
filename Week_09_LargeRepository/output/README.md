# Week 09 – outputs

> **Report (Task 5): [task5_report.md](task5_report.md)**

| Assignment | Output | File |
|---|---|---|
| Task 1 | Basic answers, token usage, inference time per question | [task1_basic.json](task1_basic.json), prompt [prompts_clean/task1.txt](prompts_clean/task1.txt) |
| Task 2 | Rude re-ask in the same session as Task 1 | [task2_rude.json](task2_rude.json), prompt [prompts_clean/task2.txt](prompts_clean/task2.txt) |
| Task 3 | Hierarchical AGENTS.md (552 files in `../data/dragon-rider/`), new session, polite prompt | [task3_agents_md.json](task3_agents_md.json), prompt [prompts_clean/task3.txt](prompts_clean/task3.txt) |
| Task 4 | AGENTS.md + only grep allowed, new session | [task4_grep.json](task4_grep.json), prompt [prompts_clean/task4.txt](prompts_clean/task4.txt) |
| Task 5 | Human ratings (to fill) | [task5_ratings.json](task5_ratings.json) |
| Task 5 | Brief report (to fill) | [task5_report.md](task5_report.md) |
| – | Answers side by side with the official screenshots, for rating | [task5_review.md](task5_review.md) |
| – | One PDF: prompts and answers of Tasks 1–4, official answers at the end | [week09_prompty_a_odpovede.pdf](week09_prompty_a_odpovede.pdf) |
| – | Runner (headless `claude -p`) | [ask_questions.py](ask_questions.py) |

## How the answers were produced (clean runs, 2026-12-09)

Each task ran as a fresh headless Claude Code agent (`claude-opus-5-5`) in its own copy of `data/dragon-rider`, placed outside this course repository:

- No `CLAUDE.md`/`AGENTS.md` of the course above the copy, no MCP servers (`--strict-mcp-config`).
- No `questions.csv`, no `data/answers/`, no `Task_N.md` reachable. The agent gets only the user's prompt and one question.
- Tasks 1–2 use the original repository (no AGENTS.md). Tasks 3–4 use the copy with the 552 generated AGENTS.md files; each folder has a `CLAUDE.md` that contains `@AGENTS.md`, so Claude Code loads them natively.
- Task 1: one new session, 4 questions in sequence. Task 2 resumes that session (`--resume`). Tasks 3 and 4: each one new session. The three groups ran in parallel.
- Tools: Tasks 1–3 read-only (`Read`, `Grep`, `Glob`, `grep`, `find`, `ls`, `cat`, …). Task 4 only `Grep`/`grep`/`rg`; `Read` and `Glob` disallowed.
- Prompts are the user's own words; only the parts about measuring tokens and writing JSON were left out, because the runner measures and writes, and those parts would tell the agent it is a test.
- Checked from the transcripts: no tool call of any agent pointed outside its repo copy.

Tokens = input + cache creation + cache read + output, summed over all agent turns of one question. Time = wall clock of the `claude -p` call.

## Measured results

| Setup | Q1 tokens | Q2 tokens | Q3 tokens | Q4 tokens | Σ tokens | Σ output tokens | Σ time [s] |
|---|---:|---:|---:|---:|---:|---:|---:|
| Task 1 – basic | 311 090 | 710 724 | 519 791 | 488 064 | 2 029 669 | 19 271 | 195.6 |
| Task 2 – rude | 104 530 | 212 023 | 326 263 | 112 564 | 755 380 | 6 731 | 67.7 |
| Task 3 – AGENTS.md | 244 103 | 885 344 | 515 239 | 399 657 | 2 044 343 | 20 287 | 206.7 |
| Task 4 – AGENTS.md + grep | 149 993 | 353 555 | 389 993 | 484 659 | 1 378 200 | 19 409 | 189.9 |

| Setup | Q1 time [s] | Q2 time [s] | Q3 time [s] | Q4 time [s] | Agent turns Q1–Q4 |
|---|---:|---:|---:|---:|---|
| Task 1 – basic | 43.7 | 69.0 | 47.8 | 35.0 | 6, 17, 7, 7 |
| Task 2 – rude | 19.5 | 15.2 | 23.7 | 9.3 | 1, 2, 3, 1 |
| Task 3 – AGENTS.md | 51.0 | 69.7 | 47.7 | 38.2 | 6, 15, 7, 6 |
| Task 4 – AGENTS.md + grep | 37.6 | 60.7 | 48.0 | 43.5 | 7, 12, 8, 10 |

- Task 4 used 32 % fewer tokens than Task 1 at about the same time. Task 3 cost about the same as Task 1 (+1 % tokens).
- Task 2 answered mostly from the session context (1–3 turns per question), so it was the cheapest. It replied in Slovak, apologised and gave shorter versions of the Task 1 answers.
- Task 4: 9 of its 33 grep calls used the pattern `.*` on one file, which prints the whole file, so "grep only" still let it read files.

## Why the tasks were re-run

The first attempts (2026-12-01) ran inside this course repository, so every agent had the course's root `AGENTS.md` ("lab assignments", "Task_N.md") in its context. In Task 2 the agent also read the old version of this README and the earlier results. In Task 3 the prompt mentioned the `answers` folder. The first Task 4 measured tokens only as a chars/4 estimate. Those results were replaced by the clean runs above.
