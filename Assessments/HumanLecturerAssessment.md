# Assessment by human lecturer

# Week 03 Prompting
- Awarded: 5b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 1b
- Commentary: nice varied choice of frameworks; look up think tags for alternative to CoT

## Task 2
- Awarded: 1b
- Commentary: appreciate enlisting of 2 models; very detailed and nice range of visualisations; look up also violin plots - might be nice e.g. for inference times

## Task 3
- Awarded: 1b
- Commentary: great that you included a range of very different metrics; F1 nicely balances precision and recall for classification/retrieval tasks and is more nuanced than the simple accuracy metric; efficiency is nice for economical decisions; noise robustness nicely nuances observations for different types of data

## Task 4
- Awarded: 2b
- Commentary: many great visualisations; appreciate boxplots with outliers - look up violin plots, they add a layer of information to boxplot; good usage of statistical tests; also look up parametrical vs. non-parametrical tests

# Week 04 Requirements
- Awarded: 5b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 5b
- Commentary: nicely intricate network with a lot of steps; I like that extraction is the part that is given extra attention (via the feedback loop) and has deterministic quote check; appreciate the mermaid diagram; topic clustering for duplicate/conflict/blacklist resolution is nice, appreciate that it came from a convoluted re-iteration; careful about restring input file extensions - you might skip important files in a different corpus; Findings and Limits sections are nice - it makes sense that 'wont' is unused because it is basically replaced by the blacklist; extra features of output document I appreciate - generation remark, overview, classification to functional/..., first mention (a unique one), priority justification (e.g. 'mentioned in 4 documents'), quotations of source documents; addition of analysis.txt is nice, priority distribution implies that you managed to keep "must" at reasonable levels; enlisting TF-IDF + cosine is cool; explicit deterministic guard to paragraph length is nice; nice that you employ several defense mechanisms against hallucinations (or 'bullshit', as the 'ChatGPT is bullshit' paper states); the ability to resume processing from any step is great; explicit benchmarking of models for extraction is cool; overall a thought-trough elaborate creation
- Breakdown:

| SPEC | IS_MET | POINTS | COMMENTARY |
|---|---|---|---|
| ANS1. At least 3 agentic (LLM-invoking) nodes | Yes | 0.4 | |
| ANS2. At least 1 deterministic (non-AI) node | Yes | 0.4 | |
| ANS3. At least 1 feedback loop | Yes | 0.4 | |
| ANS4. At least 3 different LLM models | Yes | 0.4 | |
| ANS5. Implemented in Python's LangGraph framework | Yes | 0.4 | |
| OS1. Single structured document | Yes | 0.33 | |
| OS2. Unique identification of each requirement | Yes | 0.33 | |
| OS3. No (semantically) duplicate requirements | Yes | 0.33 | |
| OS4. Tracing - for each requirement, from which input documents was it derived? | Yes | 0.33 | |
| OS5. Each requirement should have a short descriptive name and a paragraph-long explanation | Yes | 0.33 | |
| OS6. Each requirement should have assigned its priority; priority scale should be explained in the document | Yes | 0 | |
| OS7. Consistency across requirements - consistent language and vocabulary, no semantically contradictive/conflicting requirements | Yes | 0.33 | |
| OS8. Completeness - Make sure not to ignore requirements from the input documents | Yes | 0.33 | |
| OS9. Blacklist - if an identified requirement is discarded because it is confiting, or nonsensical, it should also be recorded in separate section with explanation why it was discarded | Yes | 0.33 | |

# Week 05 Designing
- Awarded: 5b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 1.5b
- Commentary: nice exploration in detail with a lot of additional questions; great that everything is prefaced with a detailed and structured analysis resulting in traceable artifacts

## Task 2
- Awarded: 1.5b
- Commentary: many thoughtful reiterations; I'd like to highlight de-duplication, keeping it short, and the explicit requirement of Mermaid diagrams; very nice, detailed, and structured ADR; both acceptance and rejection reasons are explicitly communicated - I would prefer the rejection reasonings near the 'Options considered' section; glossary is a nice touch as is the scoring matrix (Comparison) - it would have been even greater with reasoning for each score (e.g. why is 'Bussiness rules correct' value 2 for Microservices) to enable easier revisions

## Task 3
- Awarded: 2b
- Commentary: great that the skill(s) enabled you to achieve result of the same quality much faster; an interesting metrics would also be explicit prompt count and typed character/word count in the table; the shortcomings of the output and flow (you miss questions being asked) can be mitigated by refining the skill(s); splitting the required skill into several fine-grained skills is a great idea; I appreciate additional materials for each skill, especially the runnable code that is also used for validation of the output (just great); the skills nicely feature the required workflow and quality checks; if some istructions are ignored (such as asking the user at some point), you try communicating them differently; the habit of storing completed (complex) tasks/sessions as skills and reusing them can help you create your own personal toolbox you can rely on

# Week 06 Implementation
- Awarded: 5.25b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 0.5b
- Commentary: CLI commands are the most reasonable option here, so nice

## Task 2
- Awarded: 0.75b
- Commentary: good that your chunking is AST-aware for code files; cool that you preface your decisions with analysis of the repository - always good to see; nice that you split large classes, and merge small chunks; on the contrary, how would you deal with large method?; also you could have handled non-code files - they are potentially relevant too

## Task 3
- Awarded: 1.5b
- Commentary: embedding LLM-generated descriptions is an extra step from embedding the code itself, but if that works, it may be worth it; nice that you used an embedder model; cool that you compared several approaches, including TF-IDF; for storage, a vector database would have been more interesting

## Task 4
- Awarded: 0.5b
- Commentary: cosine for vector similarity is the default, but usually also the best, so nice; cool that you also evaluated your design decisions

## Task 5
- Awarded: 1b
- Commentary: great that the setup works and that you make an extensive comparison of approaches and models; I would like to highlight your finding that small models work when given the right context - this is basically why the whole ecosystem of harnesses exist - to power up strong models, but also to achieve comparable results with small ones (because access to strong models may be limited); usually (not literally, of course), next generation of LLMs renders previous harnesses/techniques useless, because the new LLM already contains its abilities - so harnesses are updated to strengthen the new models

## Bonus 1
- Awarded: 1b
- Commentary: nice remark about deterministically finding dependencies and about when similarity based retrieval would work; moreover, similarity retrieval as an addition to your pipeline can help enforce e.g. repository-level consistency; also nice remark about dynamic context size; emphasis on chunk's context/surroundings is a great mindful addition; also nice addition of reranker and constrained feedback loop

# Week 08 Dissecting
- Awarded: 5.75b out of 5b
- Commentary: task 2 - note that claude code also supports invoking skills as slash commands; task 4 - I would consider output styles and subagents as valid options for this task, I also found https://github.com/anthropics/claude-code/issues/27359 but perhaps overkill for this lab, but you gave us no example of any of the options you listed; task 6 - it would be interesting to investigate why subagents did not respect the rule (I would consider any Claude to be powerful enough to respect defined rules); task 10 - cool that you do not have to rely on copy-pasting between different harnesses/interfaces, although I assume this constrains you to Claude, so you could easily perform cross-check/comparison/invocation of different models (from different vendors/families I mean), althought with powerhouse like Claude you likely do not really need it, after consultations with Claude, do you also store the plan as a plan file on disk? Might be worth looking into

## Task 1 - System prompt
- Awarded: 0.5b

## Task 2 - Slash command
- Awarded: 0.5b

## Task 3 - AGENTS.md
- Awarded: 0.5b

## Task 4 - Profile / mode
- Awarded: 0.25b

## Task 5 - Skill
- Awarded: 0.5b

## Task 6 - Subagents
- Awarded: 0.5b

## Task 7 - MCP tools
- Awarded: 0.5b

## Task 8 - Rules
- Awarded: 0.5b

## Task 9 - Stored configuration
- Awarded: 1b

## Task 10 - Bonus: typical LLM workflow
- Awarded: 1b

# Week 09 Large Repository
- Awarded: 5b out of 5b
- Commentary: the rude prompt is exactly as rude as I hoped; nice that your ratings also feature explanations; cool that you measure and persist such detailed telemetry during the experiments - great grounds for detailed analysis in the end (well, maybe out of scope for these labs, but very on point e.g. for thesis); your basic setup is so powerful that other approaches hinder the quality rather than improve it - some more difficult task where your basic setup struggles might be more interesting to observe; your remark about rude's cost is on point - as rude is more of a correctional mechanism rather than standalone approach - so if used as standalone approach, costs of preceeding session ('basic', in our case) should be added to its costs; do you know for sure that the provided answers came from human?; seems like grep search suits your setup - seems to be the general trend for Claude in this lab - especially in terms of costs; the rude mostly helps when your agent jams and refuses to respect some rules or constraints (recently, mine refused to stop trying to access external directories despite repeated instructions not to until I wrote 'F*ck!!!'); the experiment's size/relevance is limited, the assignment was trying to be mindful of your tokens, hopefully you will keep these approaches in mind in future

## Task 1 - Basic
- Awarded: 1b

## Task 2 - Rude
- Awarded: 1b

## Task 3 - Hierarchic Agents.md
- Awarded: 1b

## Task 4 - Hierarchic Agents.md + Grep
- Awarded: 1b

## Task 5 - Comparison
- Awarded: 1b