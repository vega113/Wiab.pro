## Tool Usage Guidance (for this setup)

Below are practical, action-focused rules for each MCP tools.

### Context7 (Up-to-date Docs)
- When to use: You need the latest, version-specific API docs or examples for a library/framework.
- How to use: Resolve the library name/version, then request focused docs by topic/section. Keep token limits reasonable; prefer concise, relevant excerpts.
- Good prompts: “Fetch docs for `/org/project@version` focused on ‘routing’”, “Get usage for `functionX` with examples for `v14`”.
- Output handling: Summarize key APIs, cite the version explicitly, and link doc URLs when provided.
- Safety: Prefer official sources; avoid relying on outdated snippets. Double-check versions before applying changes.

### Sequential Thinking (Planning)
- Always plan: Start complex tasks with a short step-by-step plan and an estimate of thoughts; mark `nextThoughtNeeded` until the solution is verified.
- Revise: Use revisions to adjust assumptions; branch when exploring alternatives; converge to the simplest correct approach.
- Finish strong: Stop only when the answer is verified and satisfactory; keep the final message concise and actionable.
- Journal link: After non-trivial work, record the plan and outcome in the journal to build future leverage.

### Filesystem (Local Files)
- Read first: Use `read_file`/`read_multiple_files` to understand context before editing; use `list_directory`/`search_files` to scope work.
- Safe edits: Prefer `edit_file` with `dryRun=true` to preview a git-style diff before applying; keep changes minimal and focused.
- Writes: Use `write_file` only inside allowed roots; avoid touching `.git/` or unrelated files. Use `create_directory` and `move_file` cautiously and only when necessary.
- Metadata: Use `get_file_info` to verify file type/size before heavy processing.
- Scope: Keep operations within `/Users/vega/devroot` (configured root) unless reconfigured.

### Fetch (HTTP Retrieval)
- Purpose: Fetch specific, authoritative pages or APIs for up-to-date facts; request structured output when supported (markdown/json) to minimize noise.
- Controls: Always set a `max_length` or similar size bound; use `raw=true` only when you need exact HTML; paginate via `start_index`/continuation when necessary.
- Source selection: Prefer official docs, standards bodies, or well-known vendors; avoid login-gated or personal data sources.
- Post-processing: Summarize key points; cite the URL; avoid dumping large bodies into context.

### Playwright (Browser Automation)
- Targeting: Use accessibility snapshots for reliable selectors; prefer roles, names, and labels over brittle CSS.
- Stability: `navigate` → wait for key text/selectors → then interact (`click`, `type`, `select_option`); use explicit timeouts.
- Read-mostly: Default to observation (snapshot, network logs, console) and safe navigation; avoid destructive actions/forms unless explicitly asked.
- Evidence: Capture a `snapshot` or `screenshot` before/after significant interactions to validate state.

### Accessibility (a11y)
- What to run: Use audit tools (e.g., `audit_webpage`, `get_summary`) against a URL or provided HTML; select WCAG tags (e.g., `wcag2a`, `wcag2aa`, `wcag21a`, `best-practice`) as needed.
- Report handling: Group issues by severity and rule; propose minimally invasive fixes with code snippets; re-run audits to verify improvements.
- Scope: Start with top templates/pages; expand once systemic issues are identified.

### Private Journal (Learning & Memory Management)
- YOU MUST use the journal tool frequently to capture technical insights, failed approaches, and user preferences.
- Before starting complex tasks, search the journal for relevant past experiences and lessons learned.
- Document architectural decisions and their outcomes for future reference.
- Track patterns in user feedback to improve collaboration over time.
- When you notice something that should be fixed but is unrelated to your current task, document it in your journal rather than fixing it immediately.
- Useful actions: `search_journal` (find precedents), `list_recent_entries` (quick review), `read_journal_entry` (deep-dive), `process_thoughts` (write new notes).

### Exa (Web Search, Crawl, Research)
- Quick search: Use `web_search_exa` for narrow queries; keep `numResults` small (3–5); prefer authoritative domains.
- Deep research: Use `deep_researcher_start` for broad/complex topics; POLL with `deep_researcher_check` until status is `completed` before summarizing.
- Crawling: Use `crawling_exa` for extracting content from a known URL; set sensible `maxCharacters`.
- Specialized: Use `linkedin_search_exa` or `company_research_exa` only when business context is explicitly requested; respect privacy and terms.
- Output: Synthesize, cite sources, and avoid pasting large raw content. Prefer concise bullet insights.