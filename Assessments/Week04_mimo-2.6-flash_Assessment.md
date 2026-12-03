# Assessment by mimo-2.6-flash

## Week 04 Requirements — Task 1
- Awarded: 5b out of 5b
- Commentary: A 13-node LangGraph pipeline (load/chunk → parallel extract → deterministic quote verification → parallel completeness review with a capped feedback loop back to extract → two-round TF-IDF-clustered merge with blacklisting → guarded prioritization → quote-anchored retrieval → grounded paragraph/name writing → deterministic id assignment and self-checked Markdown rendering) addresses all 5 ANS and all 9 OS specs (14/14, 4.97b). Strengths are the six LLM nodes paired with seven deterministic guard nodes, a real review_gate→extract loop, and a single output document with unique REQ-/BL- ids, per-requirement source tracing, explained MoSCoW scale and a reasoned blacklist. Residual gaps are minor and self-documented: a few semantic duplicates remain (two identical-name pairs, e.g. REQ-040/REQ-041) and vocabulary is mostly, but not fully, unified (user 45x vs patron 327x) — both are addressed by dedicated network elements per the assignment's "addressed, not necessarily perfect" clause.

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
| OS6. Each requirement should have assigned its priority; priority scale should be explained in the document | Yes | 0.33 | |
| OS7. Consistency across requirements - consistent language and vocabulary, no semantically contradictive/conflicting requirements | Yes | 0.33 | |
| OS8. Completeness - Make sure not to ignore requirements from the input documents | Yes | 0.33 | |
| OS9. Blacklist - if an identified requirement is discarded because it is confiting, or nonsensical, it should also be recorded in separate section with explanation why it was discarded | Yes | 0.33 | |

### Evidence for each met requirement

<!-- For every met requirement, provide:
     **ANSx / OSx** - <file:line> — <symbol/function/field/prompt-line> — <one sentence explaining why this satisfies the requirement>
     Leave COMMENTARY blank in the table for met rows; only fill COMMENTARY for rows that are NOT met.
-->

- **ANS1** - `network.py:184,228,287,327,390,425` — `extract`, `review_completeness`, `merge_and_resolve`, `prioritize`, `write_paragraphs`, `name_requirements` — six distinct nodes invoke the OpenAI API via `chat.completions.parse`, well above the required three.
- **ANS2** - `network.py:88,139,206,251,365,440,446` — `load_corpus`, `chunk_documents`, `verify_evidence`, `review_gate`, `retrieve_context`, `assign_ids`, `render_doc` — seven pure-code nodes (no API calls) handle loading, chunking, quote verification, loop gating, retrieval, id assignment and rendering.
- **ANS3** - `network.py:157-160,509-512` — `fan_out_feedback` + conditional `route` edge out of `review_gate` — the reviewer's verified "missing" items are fed back as re-extraction tasks to `extract`, capped by `MAX_REEXTRACTIONS = 2` (`network.py:30`), with the loop covered by `test_network.py:53` (`test_loop_stops_at_cap_and_only_reextracts_flagged_docs`).
- **ANS4** - `network.py:28-29` — `MODELS` dict — three different models are used: `gpt-5.6-luna` (extract, paragraph), `gpt-6-luna` (review, merge), `gpt-5.4-nano` (prioritize, name), all from the allowed list.
- **ANS5** - `network.py:11,487,515` — `StateGraph(State)` … `graph.compile()` — the network is built with `langgraph.graph.StateGraph`, `Send` fan-outs (`network.py:152-171`) and conditional edges, and streamed in `main()`.
- **OS1** - `render.py:38-81` (`render_markdown`) / `network.py:446-456` (`render_doc`) — the whole run is written as one structured Markdown file (`output/requirements.md`) containing priority scale, overview table, priority-grouped requirement entries and a blacklist section, and `check_document` fails the run otherwise.
- **OS2** - `render.py:15-27` (`assign_ids`) — ids `REQ-001…REQ-421` / `BL-001…BL-025` are assigned deterministically after deduplication (never by a model), and uniqueness is enforced by the self-check `render.py:87-89` ("OS2: requirement ids are missing or not unique").
- **OS3** - `merge.py:12-37` (`MERGER_PROMPT` rule "1. MERGE duplicates") + `merge.py:94-111` (`cluster_batches`) + `network.py:287-309` (`merge_and_resolve`, `MERGE_ROUNDS = 2`) — duplicates are merged by a dedicated node that topical-clusters candidates (TF-IDF cosine) so duplicates land in one batch and re-clusters the output in a second round; `output/analysis.txt:40` shows only 2 identical-name pairs remain, which is within the assignment's "addressed, not perfect" clause.
- **OS4** - `network.py:59-69` (`Candidate.source_doc`) → `merge.py:130-137` (`_combine` builds `sources` from original items "so tracing cannot be damaged") → `render.py:65` (`**Sources:**`) — every requirement entry lists the source documents (e.g. `output/requirements.md:448`) plus verbatim quotes with their document, and `output/analysis.txt:12-33` confirms all 20 documents are traced.
- **OS5** - `extraction.py:18-20` (title + self-contained description), `elaborate.py:6-19` (`PARAGRAPH_PROMPT`: one 3-5 sentence, 60-120 word paragraph), `network.py:390-410` (`write_paragraphs`), `network.py:425-437` (`name_requirements`) — each entry has a 3-6 word name and a paragraph-long explanation (avg 419 chars, `output/analysis.txt:9`; e.g. `output/requirements.md:443-450`).
- **OS6** - `priority.py:13-21` (`LEVELS`, `PRIORITY_SCALE`) + `render.py:42-51` — every requirement gets a `Must/Should/Could` priority with a `priority_basis` reason (`render.py:62`), and the document opens with a "## Priority scale" section defining each level and how a level is chosen (`output/requirements.md:5-13`).
- **OS7** - `merge.py:22-24` ("Use consistent vocabulary: one term per concept"), `merge.py:26-29` ("BLACKLIST items … conflict … Never merge conflicting items"), `elaborate.py:16-17` (fixed vocabulary patron/staff/item/branch) — consistency and non-contradiction are enforced by the merger and paragraph prompts, and real contradictions are blacklisted with `conflicts_with` cross-links (e.g. `output/requirements.md:5241-5242`, 4 conflicts per `output/analysis.txt:10`).
- **OS8** - `review.py:4-17` (`REVIEWER_PROMPT`) + `network.py:228-248` (`review_completeness`) + `network.py:157-160` (`fan_out_feedback`) — a dedicated reviewer node re-reads every document against what was extracted and drives re-extraction of missed items; `output/analysis.txt:33-34` shows all 20 documents contributed requirements with only ~0.4% of candidate misses still open.
- **OS9** - `merge.py:26-37` (blacklist with reason + category) → `render.py:71-80` (Blacklist section) → `output/requirements.md:5235-5366` — discarded items are recorded in a separate "## Blacklist" section with id, category, explanation and sources (25 entries: 4 conflicts with `Conflicts with:` links, 21 nonsense/too-vague reasons), verified by the self-check `render.py:100-107`.
