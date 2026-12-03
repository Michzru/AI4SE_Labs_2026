# Assessment by laguna-s-2.1

## Week 04 Requirements — Task 1
- Awarded: 4.97b out of 5b
- Commentary: The student built a sophisticated LangGraph pipeline (13 nodes, 6 LLM-invoking and 7 deterministic) that turns a corpus directory into one Markdown requirements document. The network uses three distinct models (gpt-5.6-luna, gpt-6-luna, gpt-5.4-nano), has a genuine feedback loop (review_completeness → review_gate → extract, capped at 2 re-extractions), and addresses every output spec via specialized nodes with code-level guards (evidence verification, TF-IDF clustering/dedup, priority baselines/clamps, grounded paragraphs with hallucination guards, and a document self-check). The code moves almost all bookkeeping (ids, tracing, ordering, priority) to deterministic nodes so LLM answers are always validated, clamped, or replaced by a fallback. All 14 requirements (ANS1–ANS5, OS1–OS9) are met.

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

**ANS1** - `network.py:184` `extract` calls `get_client().chat.completions.parse(model=MODELS["extract"], ...)` (gpt-5.6-luna); `network.py:228` `review_completeness` invokes the API (gpt-6-luna); `network.py:267` `merge_batch` (via `merge_and_resolve`) issues an API call (gpt-6-luna); `network.py:312` `prioritize_batch` (via `prioritize`); `network.py:378` `write_batch` (via `write_paragraphs`); `network.py:413` `name_batch` (via `name_requirements`). Six distinct LLM-invoking nodes, well above the minimum of 3.

**ANS2** - `network.py:88` `load_corpus` reads files from disk with no LLM; `network.py:139` `chunk_documents` splits text deterministically; `network.py:206` `verify_evidence` checks each quote via normalized substring comparison (`squash`); `network.py:251` `review_gate` joins reviews and decides feedback without an API call; `network.py:365` `retrieve_context` does TF-IDF retrieval; `network.py:440` `assign_ids` and `network.py:446` `render_doc` are pure code. Seven deterministic nodes.

**ANS3** - `network.py:228-264` the `review_completeness` node (LLM) finds missing requirements per document, `review_gate` (deterministic, `network.py:251`) collects the feedback, and `network.py:501-512` wires a conditional edge that routes back to `extract` only when `state["feedback"]` is non-empty; `network.py:157-160` `fan_out_feedback` re-extracts only the chunks of flagged documents with the reviewer's feedback; the loop is capped at `MAX_REEXTRACTIONS = 2` (`network.py:30`). `test_network.py:50-87` `FeedbackLoopTest` verifies the cap stops the loop after the initial review + 2 re-extractions.

**ANS4** - `network.py:28` `MODELS = {"extract": "gpt-5.6-luna", "review": "gpt-6-luna", "merge": "gpt-6-luna", "prioritize": "gpt-5.4-nano", "paragraph": "gpt-5.6-luna", "name": "gpt-5.4-nano"}` defines three distinct models.

**ANS5** - `network.py:11-12` imports `StateGraph` and `Send` from `langgraph`; `network.py:487` creates `graph = StateGraph(State)`; `network.py:488-490` adds nodes; `network.py:498-512` wires edges including conditional fan-out via `Send`; `network.py:515` `graph.compile()`; `network.py:576` `graph.stream()` with `max_concurrency`. The `State` TypedDict uses `Annotated[list, operator.add]` reducers (`network.py:76,82`).

**OS1** - `render.py:38` `render_markdown` assembles all sections (priority scale, overview, per-requirement entries, blacklist) into one string; `network.py:446-455` `render_doc` writes it to a single file `output/requirements.md`. The output file confirms a single document (5367 lines, one file).

**OS2** - `render.py:15-18` `assign_ids` assigns `REQ-001`...`REQ-N` to requirements and `BL-001`... to blacklist items, ordered by priority then date; `render.py:88` the self-check `check_document` verifies `len(set(ids)) != len(ids)` (uniqueness). Output confirms `REQ-001`...`REQ-421` and `BL-001`...`BL-025`.

**OS3** - `merge.py:12-37` `MERGER_PROMPT` explicitly instructs merging duplicates ("Items that express the same need form one group"); `merge.py:94-111` `cluster_batches` groups topically similar items by TF-IDF cosine similarity; `network.py:35` `MERGE_ROUNDS = 2` runs a second round that re-clusters the merged output to catch cross-cluster duplicates; `merge.py:114-178` `apply_merge` combines member_ids so dedup is traceable. `analysis.txt:39-40` runs the duplicate detector; near-duplicates that remain fall into distinct testable requirements.

**OS4** - `network.py:48-49,95` assigns each document an id = its relative path (used for tracing); `network.py:200,221` each candidate carries `source_doc`; `merge.py:64-72` `to_item` and `merge.py:130-138` `_combine`/`apply_merge` preserve `sources` (list of source doc ids) from original candidates; `render.py:65` renders `**Sources:**` for every requirement; `render.py:96-97` self-check flags any requirement without sources. `analysis.txt:12-34` confirms all 20 documents contribute and traces requirements to 1/2/3+ source documents.

**OS5** - `extraction.py:28-34,18-20` the `Requirement` schema requires `title` (3-8 words) and `description` (one self-contained paragraph); `elaborate.py:6-19` `PARAGRAPH_PROMPT` writes a grounded 3-5 sentence paragraph (60-120 words); `elaborate.py:60` `paragraph_ok` guards paragraph length (150-1200 chars); `elaborate.py:21-27,68` `NAME_PROMPT` + `name_ok` produce 3-6 word Title Case names; `render.py:61,66` renders each requirement's name as a heading and its paragraph; `render.py:92` self-check verifies name + description present. Output confirms 421 requirements each with a name heading and description paragraph (avg 419 chars per `analysis.txt:9`).

**OS6** - `priority.py:13-21` defines `LEVELS = ["Must", "Should", "Could"]` and `PRIORITY_SCALE` explaining each level; `priority.py:82-91` `baseline` deterministically assigns a level from signals (source count, strong wording, explicit tags) with explanation text; `network.py:354-358` every requirement gets a `priority` and `priority_basis`; `render.py:42-51` writes the `## Priority scale` section into the document with each level's explanation and how a level is chosen; `render.py:62` shows `**Priority:** <level> - <basis>` per requirement; `render.py:94-95` self-check verifies every priority is valid. The generated document (`requirements.md:5-13`) confirms the priority scale section and per-requirement priorities.

**OS7** - `merge.py:12-25` `MERGER_PROMPT` enforces "one term per concept" and requires merging only true duplicates while keeping distinct ones, plus conflict resolution; `elaborate.py:16-17` `PARAGRAPH_PROMPT` mandates "patron" (never user/borrower/customer), "staff", "item" (not copy), "branch"; `elaborate.py:26` `NAME_PROMPT` uses the same controlled vocabulary; `render.py:7-11` maps blacklist categories consistently. `analysis.txt:57-61` reports vocabulary variant usage showing near-unified terminology (patron 327x vs user 45x); the model resolves 4 conflicts into the blacklist.

**OS8** - `network.py:228-264` `review_completeness` (LLM, gpt-6-luna) reads each whole document with its extracted requirements and lists what was missed; `network.py:251-264` `review_gate` drops items with unverifiable quotes (hallucination guard) and feeds the rest back; `network.py:157-160` `fan_out_feedback` re-extracts only the chunks of flagged documents; the loop is capped at 2 iterations (`network.py:30`). `analysis.txt:4` shows the reviewer found 8→4→3 missing items across rounds and `analysis.txt:33` confirms all 20 documents contribute requirements.

**OS9** - `merge.py:26-37` `MERGER_PROMPT` defines blacklist categories (conflict, nonsense, out_of_scope) with instructions; `merge.py:46-51` `BlacklistItem` schema includes `reason`, `category`, and `conflicts_with`; `merge.py:163-175` `apply_merge` builds blacklist records from original items (preserving tracing); `render.py:7-11` `CATEGORY_TEXT` explains each category; `render.py:71-81` renders a separate `## Blacklist` section with title, reason, category, conflicts, and sources for every discarded item; `render.py:100-104` self-check verifies each blacklist entry has a reason and appears in the document. `analysis.txt:10,79` reports 25 blacklisted items (conflicts: 4, nonsense: 21) with categories and `conflicts_with` links.
