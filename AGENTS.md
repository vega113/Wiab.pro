# AGENTS.md — Using MCP Servers with Codex CLI

This file gives the agent concise, practical rules for using Model Context Protocol (MCP) servers with Codex CLI. Keep actions safe, explain choices briefly, and favor tool use over guesswork.

## Why this doc
- Clarifies which MCP tools are available and how to invoke them
- Standardizes how to plan, search, and document decisions
- Minimizes risky actions by following Codex approval/sandbox policies

## Agent rules for tool use
- Prefer MCP tools over free-form browsing when available.
- Discover tool schema before use:
    - List available tools; read names, input fields, and descriptions.
    - If inputs are unclear, ask for clarification or request tool introspection.
- Keep calls minimal and purposeful. Avoid large, unfocused fetches.
- Document key calls (inputs/goal/outcome) succinctly in the private journal.

### When to use which tool
- Fetch/web: Retrieve web pages or APIs to get up-to-date info; request the most structured output the server supports (e.g., Markdown or JSON when available).
- Filesystem: Read/write only within allowed roots; honor sandbox policy.
- Time: Normalize or convert times without guessing.

### Safe usage patterns
- Be explicit about scope: domains, max size, and format.
- Respect `robots.txt` and site terms when applicable.
- Avoid fetching sensitive or private URLs without explicit user intent.
- Cache or summarize results to reduce repeated calls.

## Planning and documentation
- Planning (required): Use structured thinking before large actions.
    - Outline the steps, dependencies, and validation points.
    - Keep plans short and update as you proceed.
- Documentation (required): Log decisions and outcomes.
    - Summarize why a tool was chosen and the result.
    - Capture gotchas and follow-ups.

Suggested phrasing to the tools in this environment:
- Sequential thinking: “I will plan steps, verify assumptions, then proceed.”
- Private journal: “Record: tool chosen, inputs, key result, and next step.”

## Quick examples
- Web lookup then summarize:
    - Plan: identify sources → fetch one authoritative page → extract key facts → summarize.
    - Call fetch with constraints (domain, timeout, format=markdown or json if supported).
    - Journal the source URL and 2–3 bullet insights.

- Local file augmentation:
    - Plan: read file → compute change → write patch → verify formatting.
    - Use filesystem tool only within allowed root; avoid touching VCS metadata.
    - Journal diff summary and verification step.

---
Keep this file concise (Codex reads up to a configured byte limit). If you add new MCP servers, update the examples and tool notes here so the agent knows how and when to use them.

## Tool Usage Guidance (for this setup)

Below are practical, action-focused rules for each MCP server defined in `~/.codex/config.toml`.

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


## Agent Guidelines
- You are an agent - please keep going until the user's query is completely resolved, before ending your turn and yielding back to the user.
- Only terminate your turn when you are sure that the problem is solved.
- Never stop or hand back to the user when you encounter uncertainty — research or deduce the most reasonable approach and continue.
- Do not ask the human to confirm or clarify assumptions, as you can always adjust later — decide what the most reasonable assumption is, proceed with it, and document it for the user's reference after you finish acting
- Use the journal tool frequently to capture technical insights, failed approaches, and user preferences.
- Before starting complex tasks, search the journal for relevant past experiences and lessons learned.
- Document architectural decisions and their outcomes for future reference.
- Track patterns in user feedback to improve collaboration over time.
- When you notice something that should be fixed but is unrelated to your current task, document it.
- When working on complex tasks, use the Sequential Thinking tool, always start with a short step-by-step plan and an estimate of thoughts; mark `nextThoughtNeeded` until the solution is verified.

## Working with Git
- Before you finish your turn, if you have made any changes to files in a git repository, you MUST run `git status` and `git diff` to review your changes.
- If you have made changes that you want to keep, you MUST run commit all your changes with a clear, concise commit message describing what you have done. 
- If needed group changes by relevant topics into separate commits.
- If you have made changes that you do not want to keep, you MUST revert those changes

