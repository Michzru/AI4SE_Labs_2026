"""Ask the questions from data/questions.csv to Claude Code (headless) and record
answers, token usage and inference time per question into a results JSON file.

Each run is stored under results["runs"][<run_key>], so tasks 1-4 share one file.

Usage (clean runs: isolated repo copy, no MCP servers):
    T="Read,Grep,Glob,Bash(grep:*),Bash(rg:*),Bash(find:*),Bash(ls:*),Bash(cat:*),Bash(head:*),Bash(tail:*),Bash(wc:*)"
    python3 ask_questions.py --run-key task1_basic --out task1.json --repo <copy>/dragon-rider --no-mcp \
        --allowed-tools "$T" --template "$(cat prompts_clean/task1.txt)"
    python3 ask_questions.py --run-key task2_rude --out task2.json --repo <copy>/dragon-rider --no-mcp \
        --allowed-tools "$T" --resume <task1 session_id> --template "$(cat prompts_clean/task2.txt)"
    python3 ask_questions.py --run-key task4_grep --out task4.json --repo <copy with AGENTS.md>/dragon-rider --no-mcp \
        --allowed-tools "Grep,Bash(grep:*),Bash(rg:*)" --disallowed-tools "Read,Glob,Agent,Task,WebFetch,WebSearch" \
        --template "$(cat prompts_clean/task4.txt)"
"""
import argparse
import csv
import html
import json
import re
import subprocess
import time
import uuid
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
REPO = ROOT / "data" / "dragon-rider"
QUESTIONS_CSV = ROOT / "data" / "questions.csv"
RESULTS = Path(__file__).resolve().parent / "results.json"
NO_MCP = False

ALLOWED_TOOLS = "Read,Grep,Glob,Bash(grep:*),Bash(rg:*),Bash(find:*),Bash(ls:*),Bash(cat:*),Bash(head:*),Bash(tail:*),Bash(wc:*)"

DEFAULT_TEMPLATE = (
    "Answer the following question about the dragon-rider repository "
    "(the current working directory). The question comes from a Q&A site.\n\n"
    "QUESTION:\n{question}"
)


def html_to_text(raw: str) -> str:
    text = re.sub(r"<br\s*/?>", "\n", raw)
    text = re.sub(r"<img[^>]*src=\"([^\"]+)\"[^>]*>", r"[image: \1]", text)
    text = re.sub(r"<[^>]+>", "", text)
    return html.unescape(text).strip()


def load_questions():
    with open(QUESTIONS_CSV, newline="", encoding="utf-8") as f:
        rows = list(csv.reader(f, delimiter="\t"))
    return [
        {"id": i, "raw_html": r[0].strip(), "text": html_to_text(r[0])}
        for i, r in enumerate(rows[1:], start=1)
        if r and r[0].strip()
    ]


def ask(prompt: str, session_id: str, resume: bool, model: str | None,
        allowed: str = ALLOWED_TOOLS, disallowed: str | None = None):
    cmd = ["claude", "-p", prompt, "--output-format", "json", "--allowedTools", allowed]
    if NO_MCP:
        cmd += ["--strict-mcp-config"]
    if disallowed:
        cmd += ["--disallowedTools", disallowed]
    cmd += ["--resume", session_id] if resume else ["--session-id", session_id]
    if model:
        cmd += ["--model", model]
    t0 = time.perf_counter()
    proc = subprocess.run(cmd, cwd=REPO, capture_output=True, text=True)
    wall = time.perf_counter() - t0
    if proc.returncode != 0:
        raise RuntimeError(f"claude failed ({proc.returncode}): {proc.stderr[-2000:]}")
    return json.loads(proc.stdout), wall


def tokens(usage: dict) -> dict:
    t = {
        "input_tokens": usage.get("input_tokens", 0),
        "cache_creation_input_tokens": usage.get("cache_creation_input_tokens", 0),
        "cache_read_input_tokens": usage.get("cache_read_input_tokens", 0),
        "output_tokens": usage.get("output_tokens", 0),
    }
    t["total_input_tokens"] = t["input_tokens"] + t["cache_creation_input_tokens"] + t["cache_read_input_tokens"]
    t["total_tokens"] = t["total_input_tokens"] + t["output_tokens"]
    return t


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--run-key", required=True)
    ap.add_argument("--setup", default="")
    ap.add_argument("--template", default=DEFAULT_TEMPLATE, help="prompt template with {question}")
    ap.add_argument("--prompts", help="JSON list of prompts (overrides template; one per question)")
    ap.add_argument("--resume", help="existing session id to continue")
    ap.add_argument("--model", default=None)
    ap.add_argument("--repo", default=None, help="repository copy the agent runs in (default: data/dragon-rider)")
    ap.add_argument("--no-mcp", action="store_true", help="start the agent without any MCP servers")
    ap.add_argument("--allowed-tools", default=ALLOWED_TOOLS, help="comma-separated tools allowed without asking")
    ap.add_argument("--disallowed-tools", default=None, help="comma-separated tools the agent may not use")
    ap.add_argument("--out", default=None, help="results JSON file (default: output/results.json)")
    args = ap.parse_args()
    global RESULTS, REPO, NO_MCP
    if args.repo:
        REPO = Path(args.repo).resolve()
    NO_MCP = args.no_mcp
    if args.out:
        RESULTS = Path(args.out).resolve()

    questions = load_questions()
    prompts = (json.loads(Path(args.prompts).read_text()) if args.prompts
               else [args.template.format(question=q["text"]) for q in questions])

    data = json.loads(RESULTS.read_text()) if RESULTS.exists() else {}
    data.setdefault("schema", {
        "runs.<key>.results[].tokens": "usage reported by Claude Code for that single prompt (all agent turns summed)",
        "runs.<key>.results[].inference_time_s": "wall-clock time of the headless claude call",
        "runs.<key>.results[].api_time_s": "time spent in model API calls (duration_api_ms)",
    })
    data["repository"] = "data/dragon-rider"
    data["questions"] = [{"id": q["id"], "text": q["text"]} for q in questions]
    runs = data.setdefault("runs", {})

    session_id = args.resume or str(uuid.uuid4())
    resume = bool(args.resume)
    run = {
        "setup": args.setup,
        "tool": "Claude Code (claude -p, headless)",
        "repo_dir": str(REPO),
        "no_mcp": NO_MCP,
        "allowed_tools": args.allowed_tools,
        "disallowed_tools": args.disallowed_tools,
        "session_id": session_id,
        "started_at": datetime.now(timezone.utc).isoformat(timespec="seconds"),
        "results": [],
    }
    for q, prompt in zip(questions, prompts):
        print(f"[{args.run_key}] Q{q['id']} ...", flush=True)
        out, wall = ask(prompt, session_id, resume, args.model, args.allowed_tools, args.disallowed_tools)
        resume = True
        run["results"].append({
            "question_id": q["id"],
            "prompt": prompt,
            "answer": out.get("result", ""),
            "model": list((out.get("modelUsage") or {}).keys()),
            "tokens": tokens(out.get("usage", {})),
            "inference_time_s": round(wall, 2),
            "duration_s": round(out.get("duration_ms", 0) / 1000, 2),
            "api_time_s": round(out.get("duration_api_ms", 0) / 1000, 2),
            "num_turns": out.get("num_turns"),
            "cost_usd": out.get("total_cost_usd"),
            "is_error": out.get("is_error", False),
        })
        print(f"  {run['results'][-1]['tokens']['total_tokens']} tokens, {wall:.1f}s", flush=True)
        runs[args.run_key] = run
        RESULTS.write_text(json.dumps(data, indent=2, ensure_ascii=False))

    res = run["results"]
    run["totals"] = {
        "total_tokens": sum(r["tokens"]["total_tokens"] for r in res),
        "output_tokens": sum(r["tokens"]["output_tokens"] for r in res),
        "inference_time_s": round(sum(r["inference_time_s"] for r in res), 2),
        "cost_usd": round(sum(r["cost_usd"] or 0 for r in res), 4),
    }
    RESULTS.write_text(json.dumps(data, indent=2, ensure_ascii=False))
    print(json.dumps(run["totals"], indent=2))


if __name__ == "__main__":
    main()
