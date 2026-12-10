import json
import urllib.request
from datetime import datetime, timezone
from pathlib import Path

USERNAME = "priyanshuranjan02"
README = Path("README.md")

QUERY = """
query userProblemsSolved($username: String!) {
    matchedUser(username: $username) {
        submitStats {
            acSubmissionNum {
                difficulty
                count
            }
        }
    }
}
"""


def fetch_stats():
    payload = {
        "query": QUERY,
        "variables": {"username": USERNAME},
    }

    request = urllib.request.Request(
        "https://leetcode.com/graphql",
        data=json.dumps(payload).encode("utf-8"),
        headers={
            "Content-Type": "application/json",
            "Referer": f"https://leetcode.com/u/{USERNAME}/",
            "User-Agent": "Mozilla/5.0",
        },
        method="POST",
    )

    with urllib.request.urlopen(request, timeout=30) as response:
        result = json.loads(response.read().decode("utf-8"))

    if result.get("errors"):
        raise RuntimeError(f"LeetCode API error: {result['errors']}")

    user = result.get("data", {}).get("matchedUser")
    if not user:
        raise RuntimeError("LeetCode user not found.")

    counts = {
        item["difficulty"]: item["count"]
        for item in user["submitStats"]["acSubmissionNum"]
    }

    required = ["All", "Easy", "Medium", "Hard"]
    if not all(key in counts for key in required):
        raise RuntimeError(f"Incomplete LeetCode statistics: {counts}")

    return counts


def update_readme(stats):
    content = README.read_text(encoding="utf-8")

    start = "<!-- LEETCODE_STATS:START -->"
    end = "<!-- LEETCODE_STATS:END -->"

    if start not in content or end not in content:
        raise RuntimeError("README statistics markers are missing.")

    updated = f"""<!-- LEETCODE_STATS:START -->
| Metric | Solved |
|---|---:|
| **Total** | **{stats['All']}** |
| Easy | {stats['Easy']} |
| Medium | {stats['Medium']} |
| Hard | {stats['Hard']} |

_Last updated: {datetime.now(timezone.utc).strftime('%Y-%m-%d %H:%M UTC')}_
<!-- LEETCODE_STATS:END -->"""

    before, remainder = content.split(start, 1)
    _, after = remainder.split(end, 1)

    README.write_text(before + updated + after, encoding="utf-8")


if __name__ == "__main__":
    statistics = fetch_stats()
    update_readme(statistics)
    print("README updated successfully:")
    print(statistics)