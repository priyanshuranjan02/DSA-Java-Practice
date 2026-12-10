import hashlib
import json
import re
import time
import urllib.error
import urllib.request
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LEETCODE_DIR = ROOT / "leetcode"
MANIFEST_PATH = LEETCODE_DIR / "manifest.json"
SUMMARY_PATH = LEETCODE_DIR / "summary.json"

USERNAME = "priyanshuranjan02"
GRAPHQL_URL = "https://leetcode.com/graphql"

EXTENSIONS = {
    ".java": "java",
    ".cpp": "cpp",
    ".sql": "mysql",
}

NEW_SOLUTION_DIRS = {
    "java": LEETCODE_DIR / "Java",
    "cpp": LEETCODE_DIR / "CPP",
    "mysql": LEETCODE_DIR / "MySQL",
}

QUESTION_QUERY = """
query questionTopics($titleSlug: String!) {
    question(titleSlug: $titleSlug) {
        questionId
        title
        topicTags {
            name
            slug
        }
    }
}
"""

# More specific categories take precedence over broad categories.
CATEGORY_PRIORITY = [
    (
        "Two Pointers",
        {"two-pointers"},
    ),
    (
        "Sliding Window",
        {"sliding-window"},
    ),
    (
        "Binary Search",
        {"binary-search"},
    ),
    (
        "Hashing",
        {"hash-table", "hash-function"},
    ),
    (
        "Stack & Queue",
        {"stack", "queue", "monotonic-stack", "monotonic-queue"},
    ),
    (
        "Linked Lists",
        {"linked-list", "doubly-linked-list"},
    ),
    (
        "Trees & BST",
        {"tree", "binary-tree", "binary-search-tree"},
    ),
    (
        "Graphs",
        {
            "graph",
            "breadth-first-search",
            "depth-first-search",
            "topological-sort",
            "union-find",
            "shortest-path",
            "minimum-spanning-tree",
            "strongly-connected-component",
        },
    ),
    (
        "Dynamic Programming",
        {
            "dynamic-programming",
            "memoization",
            "0-1-knapsack",
            "complete-knapsack",
            "knapsack-problem",
        },
    ),
    (
        "Recursion & Backtracking",
        {"recursion", "backtracking"},
    ),
    (
        "Greedy",
        {"greedy"},
    ),
    (
        "Arrays & Strings",
        {"array", "string", "matrix"},
    ),
]


def sha256_file(path):
    digest = hashlib.sha256()

    with path.open("rb") as file:
        for chunk in iter(lambda: file.read(8192), b""):
            digest.update(chunk)

    return digest.hexdigest()


def load_json(path):
    with path.open(encoding="utf-8") as file:
        return json.load(file)


def save_json(path, data):
    path.write_text(
        json.dumps(data, indent=2, ensure_ascii=False) + "\n",
        encoding="utf-8",
    )


def parse_problem_filename(path):
    match = re.match(r"^(\d+)-(.+)$", path.stem)

    if not match:
        return None

    problem_id, title_slug = match.groups()
    title = title_slug.replace("-", " ").strip().title()

    return problem_id, title, title_slug.lower()


def collect_repository_counts():
    counts = Counter()

    for path in LEETCODE_DIR.rglob("*"):
        if path.is_file() and path.suffix.lower() in EXTENSIONS:
            counts[EXTENSIONS[path.suffix.lower()]] += 1

    counts["total"] = sum(counts.values())
    return counts


def fetch_topic_tags(slug):
    payload = {
        "query": QUESTION_QUERY,
        "variables": {"titleSlug": slug},
    }

    request = urllib.request.Request(
        GRAPHQL_URL,
        data=json.dumps(payload).encode("utf-8"),
        headers={
            "Content-Type": "application/json",
            "Referer": f"https://leetcode.com/problems/{slug}/",
            "User-Agent": "Mozilla/5.0",
        },
        method="POST",
    )

    with urllib.request.urlopen(request, timeout=30) as response:
        result = json.loads(response.read().decode("utf-8"))

    if result.get("errors"):
        raise RuntimeError(f"LeetCode API error: {result['errors']}")

    question = result.get("data", {}).get("question")

    if not question:
        raise RuntimeError(f"LeetCode question not found for slug: {slug}")

    return [
        tag["slug"]
        for tag in question.get("topicTags", [])
        if tag.get("slug")
    ]


def classify_topic_tags(tags):
    tag_set = set(tags)

    for category, matching_tags in CATEGORY_PRIORITY:
        if tag_set & matching_tags:
            return category

    return "Unclassified"


def enrich_auto_registered_entries(manifest):
    updated = []

    for entry in manifest.get("entries", []):
        # Only enrich entries created by this synchronizer.
        if entry.get("retrieval_status") != "tracked_by_repository_sync":
            continue

        # Never overwrite a manually assigned category or existing tags.
        if entry.get("category") != "Unclassified":
            continue

        if entry.get("topic_tags"):
            continue

        slug = entry.get("slug")

        if not slug:
            print(
                f"WARNING: Missing slug for problem "
                f"{entry.get('problem_id')}"
            )
            continue

        try:
            tags = fetch_topic_tags(slug)

            if not tags:
                print(
                    f"WARNING: No topic tags returned for "
                    f"{entry.get('problem_id')} - {entry.get('title')}"
                )
                continue

            category = classify_topic_tags(tags)

            entry["topic_tags"] = tags
            entry["category"] = category
            entry["detail"] = (
                "Automatically registered from a LeetPush directory. "
                "Topic metadata retrieved from LeetCode GraphQL."
            )

            updated.append(entry)

            print(
                f"CLASSIFIED: {entry.get('problem_id')} - "
                f"{entry.get('title')} -> {category}"
            )
            print(f"  Tags: {', '.join(tags)}")

            # Keep requests spaced apart.
            time.sleep(0.5)

        except (
            urllib.error.URLError,
            urllib.error.HTTPError,
            TimeoutError,
            RuntimeError,
            json.JSONDecodeError,
        ) as error:
            print(
                f"WARNING: Could not classify "
                f"{entry.get('problem_id')} - {entry.get('title')}: {error}"
            )

    return updated


def sync_manifest(manifest):
    entries = manifest.setdefault("entries", [])

    known_paths = {
        entry["file_path"]
        for entry in entries
        if entry.get("file_path")
    }

    known_problem_ids = {
        (str(entry.get("problem_id")), entry.get("language"))
        for entry in entries
    }

    added = []

    for language, directory in NEW_SOLUTION_DIRS.items():
        if not directory.exists():
            continue

        for path in sorted(directory.rglob("*")):
            if not path.is_file() or path.suffix.lower() not in EXTENSIONS:
                continue

            relative_path = path.relative_to(ROOT).as_posix()

            if relative_path in known_paths:
                continue

            parsed = parse_problem_filename(path)

            if not parsed:
                print(f"SKIPPED: Cannot parse filename: {relative_path}")
                continue

            problem_id, title, slug = parsed
            identity = (problem_id, language)

            if identity in known_problem_ids:
                raise RuntimeError(
                    f"Duplicate problem/language detected: {identity}. "
                    "Review the existing manifest before continuing."
                )

            entry = {
                "problem_id": problem_id,
                "title": title,
                "slug": slug,
                "submission_id": "",
                "language": language,
                "submission_timestamp": "",
                "category": "Unclassified",
                "file_path": relative_path,
                "code_hash": sha256_file(path),
                "retrieval_status": "tracked_by_repository_sync",
                "detail": (
                    "Automatically registered from a LeetPush directory. "
                    "Topic metadata has not yet been resolved."
                ),
                "topic_tags": [],
            }

            entries.append(entry)
            known_paths.add(relative_path)
            known_problem_ids.add(identity)
            added.append(relative_path)

    return added


def update_summary(summary, counts, manifest):
    # Preserve all historical import metrics.
    summary["total_code_files"] = counts["total"]
    summary["current_java_files"] = counts["java"]
    summary["current_cpp_files"] = counts["cpp"]
    summary["current_mysql_files"] = counts["mysql"]
    summary["manifest_entries"] = len(manifest["entries"])
    summary["unregistered_code_files"] = (
        counts["total"] - len(manifest["entries"])
    )

    return summary


def main():
    manifest = load_json(MANIFEST_PATH)
    summary = load_json(SUMMARY_PATH)

    added = sync_manifest(manifest)
    enriched = enrich_auto_registered_entries(manifest)

    counts = collect_repository_counts()
    summary = update_summary(summary, counts, manifest)

    if summary["unregistered_code_files"] < 0:
        raise RuntimeError(
            "Manifest contains more entries than repository code files. "
            "Review duplicate or missing paths."
        )

    save_json(MANIFEST_PATH, manifest)
    save_json(SUMMARY_PATH, summary)

    print("\nRepository synchronization completed.")
    print(f"New manifest entries: {len(added)}")
    print(f"Entries classified: {len(enriched)}")

    for path in added:
        print(f"  + {path}")

    print("\nCurrent repository counts:")
    print(f"Java:  {counts['java']}")
    print(f"C++:   {counts['cpp']}")
    print(f"MySQL: {counts['mysql']}")
    print(f"Total: {counts['total']}")
    print(f"Manifest entries: {len(manifest['entries'])}")
    print(f"Unregistered files: {summary['unregistered_code_files']}")


if __name__ == "__main__":
    main()
