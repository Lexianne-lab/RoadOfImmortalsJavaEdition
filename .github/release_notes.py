"""Prints the notes for the next release: the bullets under the first "## " heading of CHANGELOG.md that the last published Beta did not have.
The game shows these notes in its update pop-up. Needs the gh command and GH_TOKEN, as in the Build APK workflow."""
import json, os, re, subprocess, sys

FALLBACK = "- Small fixes and improvements."
REPO = os.environ.get("GITHUB_REPOSITORY", "Lexianne-lab/RoadOfImmortalsJavaEdition")


def bullets(text):
    return [l.strip() for l in text.splitlines() if l.startswith("- ")]


def notes(now, before):
    now = now.split("\n## ", 2)[1]  # older versions stay on the Patch Notes page
    old = set(bullets(before))
    return "\n".join(b for b in bullets(now) if b not in old) or FALLBACK


def gh(*args):
    return subprocess.run(["gh", "api", *args], capture_output=True, text=True)


def last_changelog():
    r = gh(f"repos/{REPO}/releases?per_page=50")
    r.check_returncode()
    builds = [int(m[1]) for x in json.loads(r.stdout) if not x["draft"] and (m := re.fullmatch(r"beta-(\d+)", x["tag_name"]))]
    if not builds:
        return ""
    r = gh("-H", "Accept: application/vnd.github.raw", f"repos/{REPO}/contents/CHANGELOG.md?ref=beta-{max(builds)}")
    if r.returncode and "404" not in r.stderr:
        sys.exit(r.stderr)
    return "" if r.returncode else r.stdout


if __name__ == "__main__":
    with open("CHANGELOG.md", encoding="utf-8") as f:
        print(notes(f.read(), last_changelog()))
