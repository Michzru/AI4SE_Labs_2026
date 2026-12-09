# Week 09 – Large repository

> **Report (Task 5): [output/task5_report.md](output/task5_report.md)**. It covers ratings, cost and the best setup.
> Ratings data: [output/task5_ratings.json](output/task5_ratings.json)

Claude Code answered 4 questions about the `dragon-rider` repository in four setups. Each answer was rated against the official answers in `data/answers/`.

| Task | Setup | Output |
|---|---|---|
| 1 | Basic: new session, no AGENTS.md | [output/task1_basic.json](output/task1_basic.json) |
| 2 | Rude: same session as Task 1 | [output/task2_rude.json](output/task2_rude.json) |
| 3 | Hierarchical AGENTS.md (552 files) + answers | [data/dragon-rider/AGENTS.md](data/dragon-rider/AGENTS.md) and one in every subfolder, [output/task3_agents_md.json](output/task3_agents_md.json) |
| 4 | AGENTS.md + only grep allowed | [output/task4_grep.json](output/task4_grep.json) |
| 5 | Human ratings and brief report | [output/task5_ratings.json](output/task5_ratings.json), [output/task5_report.md](output/task5_report.md) |

Every JSON file holds, per question, the prompt, the answer, token usage and inference time.

**Result:** Task 4 (AGENTS.md + grep) answered best: average score 8.75/10, with about a third fewer tokens than Tasks 1 and 3.

More detail in [output/README.md](output/README.md): how the runs were isolated, all measurements, and the runner. To read everything in one file: [output/week09_prompty_a_odpovede.pdf](output/week09_prompty_a_odpovede.pdf) (prompts, answers, official answers).
