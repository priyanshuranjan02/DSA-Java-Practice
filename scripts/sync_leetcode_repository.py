import hashlib
import json
import re
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LEETCODE_DIR = ROOT / "leetcode"
MANIFEST_PATH = LEETCODE_DIR / "manifest.json"
SUMMARY_PATH = LEETCODE_DIR / "summary.json"

EXTENSIONS = {
    ".java": "java",
    ".cpp": "cpp",
    ".sql": "mysql",
}

# Only scan the new LeetPush directory for automatic registration.
NEW_SOLUTION_DIRS = {
    "java": LEETCODE_DIR / "Java",
    "cpp": LEETCODE_DIR / "CPP",
    "mysql": LEETCODE_DIR / "MySQL",
}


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
    # Update only the fields representing current repository inventory.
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