import json
import urllib.request
from datetime import datetime, timezone
from pathlib import Path

USERNAME = "priyanshuranjan02"
README = Path("README.md")
DASHBOARD = Path("assets/leetcode-dashboard.svg")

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
        raise RuntimeError(f"Incomplete statistics: {counts}")

    return counts


def generate_dashboard(stats):
    total = stats["All"]
    easy = stats["Easy"]
    medium = stats["Medium"]
    hard = stats["Hard"]

    if total <= 0:
        raise RuntimeError("Total solved count must be positive.")

    updated = datetime.now(timezone.utc).strftime(
        "%d %b %Y · %H:%M UTC"
    )

    difficulties = [
        ("Easy", easy, "#22C55E"),
        ("Medium", medium, "#F59E0B"),
        ("Hard", hard, "#F43F5E"),
    ]

    bars = []

    for index, (name, count, color) in enumerate(difficulties):
        y = 245 + index * 62
        percentage = count / total * 100
        bar_width = 660 * percentage / 100

        bars.append(f"""
        <text x="80" y="{y}" class="label">{name}</text>
        <text x="820" y="{y}" text-anchor="end" class="value">
            {count} · {percentage:.1f}%
        </text>
        <rect x="80" y="{y + 14}" width="740" height="13"
              rx="6.5" fill="#30394A"/>
        <rect x="80" y="{y + 14}" width="{bar_width:.2f}" height="13"
              rx="6.5" fill="{color}"/>
        """)

    svg = f"""<svg xmlns="http://www.w3.org/2000/svg"
    width="900" height="510" viewBox="0 0 900 510">
    <defs>
        <linearGradient id="bg" x1="0" y1="0" x2="1" y2="1">
            <stop offset="0%" stop-color="#171D2B"/>
            <stop offset="100%" stop-color="#101522"/>
        </linearGradient>
        <style>
            .title {{
                font: bold 27px Arial, sans-serif;
                fill: #FFFFFF;
            }}
            .subtitle {{
                font: 14px Arial, sans-serif;
                fill: #A5B0C2;
            }}
            .label {{
                font: 17px Arial, sans-serif;
                fill: #DCE3EF;
            }}
            .value {{
                font: bold 17px Arial, sans-serif;
                fill: #FFFFFF;
            }}
            .metric {{
                font: bold 38px Arial, sans-serif;
                fill: #FFFFFF;
            }}
            .small {{
                font: 13px Arial, sans-serif;
                fill: #A5B0C2;
            }}
        </style>
    </defs>

    <rect width="900" height="510" rx="22" fill="url(#bg)"/>
    <rect x="1" y="1" width="898" height="508" rx="21"
          fill="none" stroke="#30394A"/>

    <text x="48" y="57" class="title">LEETCODE DASHBOARD</text>
    <text x="48" y="84" class="subtitle">
        Problem-solving progress · {USERNAME}
    </text>

    <rect x="716" y="30" width="136" height="32"
          rx="16" fill="#123C30"/>
    <circle cx="737" cy="46" r="5" fill="#22C55E"/>
    <text x="750" y="51"
          font-family="Arial" font-size="13"
          font-weight="bold" fill="#4ADE80">LIVE STATS</text>

    <rect x="48" y="112" width="804" height="93"
          rx="14" fill="#222C3D"/>

    <text x="75" y="146" class="small">TOTAL PROBLEMS SOLVED</text>
    <text x="75" y="190" class="metric">{total}</text>

    <line x1="475" y1="130" x2="475" y2="188"
          stroke="#465165"/>

    <text x="515" y="146" class="small">LARGEST CATEGORY</text>
    <text x="515" y="180"
          font-family="Arial" font-size="23"
          font-weight="bold" fill="#FBBF24">Medium</text>
    <text x="515" y="197" class="small">{medium} solved</text>

    <text x="80" y="225" class="small">DIFFICULTY DISTRIBUTION</text>

    {''.join(bars)}

    <line x1="48" y1="444" x2="852" y2="444"
          stroke="#30394A"/>

    <text x="48" y="476" class="small">
        Updated automatically via GitHub Actions
    </text>
    <text x="852" y="476" text-anchor="end" class="small">
        {updated}
    </text>
    </svg>
    """

    DASHBOARD.parent.mkdir(parents=True, exist_ok=True)
    DASHBOARD.write_text(svg, encoding="utf-8")


def update_readme(stats):
    content = README.read_text(encoding="utf-8")

    start = "<!-- LEETCODE_STATS:START -->"
    end = "<!-- LEETCODE_STATS:END -->"

    if content.count(start) != 1 or content.count(end) != 1:
        raise RuntimeError("README statistics markers are missing or duplicated.")

    if content.index(start) > content.index(end):
        raise RuntimeError("README statistics markers are in the wrong order.")

    updated = f"""<!-- LEETCODE_STATS:START -->
![LeetCode Dashboard](assets/leetcode-dashboard.svg)

| Metric | Solved |
|---|---:|
| **Total** | **{stats['All']}** |
| Easy | {stats['Easy']} |
| Medium | {stats['Medium']} |
| Hard | {stats['Hard']} |
<!-- LEETCODE_STATS:END -->"""

    before, remainder = content.split(start, 1)
    _, after = remainder.split(end, 1)

    README.write_text(before + updated + after, encoding="utf-8")


if __name__ == "__main__":
    statistics = fetch_stats()
    generate_dashboard(statistics)
    update_readme(statistics)

    print("LeetCode dashboard generated successfully!")
    print(statistics)