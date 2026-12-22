"""Stops the build with a clear message if a file in assets/story has a mistake. The format is explained in assets/story/README.md."""
import glob, os, re, sys

FACE = set("calm smile laugh sad angry shock worry smirk cry tired shy fierce".split())
TAGS = FACE | set("hop shake nod lean sink pop ! sweat anger heart note dots zzz".split())
SCENES = set("shop room home street campus river arena stage clinic batok library field gate bbc carabao cofes".split())
FILES = ["pader", "kidlat", "hiraya", "barya", "sagwan", "team"]
LIMIT = 170
errors = []


def cast(path):
    people = {}
    for n, line in enumerate(open(path, encoding="utf-8"), 1):
        if not line.strip() or line.startswith("#"):
            continue
        c = [x.strip() for x in line.split("|")]
        try:
            assert len(c) == 11, "needs 11 columns"
            assert c[3] in ("girl", "boy"), "column 4 must be girl or boy"
            for v, top in zip(c[4:9], (7, 11, 6, 4, 6)):
                assert v.isdigit() and int(v) <= top, f"{v} is out of range"
            assert all(re.fullmatch(r"[0-9A-Fa-f]{6}", v) for v in c[9:]), "colours need 6 hex digits"
            assert c[0] not in people, "is listed twice"
        except AssertionError as e:
            errors.append(f"cast.txt line {n}: {c[0]} {e}")
        else:
            people[c[0]] = int(m[1]) if (m := re.search(r", (\d+)$", c[2])) else 0
    return people


def check(path, people):
    name, hero, chapters = os.path.basename(path), None, []

    def bad(n, text):
        errors.append(f"{name} line {n}: {text}")

    prev = ""
    for n, raw in enumerate(open(path, encoding="utf-8"), 1):
        line = raw.strip()
        if not line:
            continue
        if line.startswith("#"):
            if not chapters: bad(n, "a label needs a chapter above it"); continue
            if line[1:] in chapters[-1]["labels"]: bad(n, f"label {line} is used twice in this chapter")
            chapters[-1]["labels"].add(line[1:]); prev = "#"; continue
        if line.startswith(">"):
            p = [x.strip() for x in line[1:].split("|")]
            if len(p) != 3 or not re.fullmatch(r"[+-]?\d", p[1]): bad(n, "an answer needs: > text | points | label"); continue
            if prev != ">": chapters[-1]["answers"].append([n, 0])
            chapters[-1]["answers"][-1][1] += 1; chapters[-1]["jumps"].append((n, p[2])); prev = ">"; continue
        m = re.match(r"([a-z]+)(?: \[([^\]]*)\])?: ?(.*)$", line)
        if not m: bad(n, f"can't read this line: {line[:50]}"); continue
        key, tags, text = m[1], [t.strip() for t in (m[2] or "").split(",") if t.strip()], m[3].strip()
        prev = key; part = [x.strip() for x in text.split("|")]
        if key == "career":
            if len(part) != 3: bad(n, "career needs: role | title | one line")
        elif key == "hero":
            hero = text
            if text not in people: bad(n, f"{text} is not in cast.txt")
        elif key in ("chapter", "heart"):
            chapters.append(dict(heart=key == "heart", labels=set(), jumps=[], answers=[], line=n))
        elif not chapters: bad(n, f"{key} needs a chapter above it")
        elif key == "with":
            for who in (hero, text):
                if people.get(who, 0) < 20: bad(n, f"{who} needs an age of 20 or more in cast.txt to be in a romance")
        elif key == "scene":
            if part[0] not in SCENES or part[1:] not in ([], ["night"], ["rain"]): bad(n, f"unknown scene {text}")
        elif key in ("enter", "exit"):
            if text not in people: bad(n, f"{text} is not in cast.txt")
        elif key == "goto": chapters[-1]["jumps"].append((n, text))
        elif key == "if":
            if len(part) != 2 or not re.fullmatch(r"(bond|love) \d+", part[0]): bad(n, "if needs: bond or love, a number | label")
            else: chapters[-1]["jumps"].append((n, part[1]))
        elif key == "match":
            if len(part) != 7 or not (part[1] + part[2]).isdigit() or not re.fullmatch(r"-?\d+,-?\d+,-?\d+", part[3]): bad(n, "match needs: team | our OVR | their OVR | early,mid,late | won | lost | tip")
            else: chapters[-1]["jumps"] += [(n, part[4]), (n, part[5])]
        elif key == "fx":
            if text not in ("shake", "confetti", "petals"): bad(n, f"unknown fx {text}")
        elif key == "ending":
            if text not in ("best", "romance"): bad(n, "ending must be best or romance")
        elif key == "title": pass
        elif key in ("narrator", "think") or key in people:
            if not text: bad(n, "this line has no text")
            if len(text) > LIMIT: bad(n, f"{len(text)} characters, the text box fits {LIMIT}")
            for t in tags:
                if t not in TAGS: bad(n, f"unknown [{t}]")
            if sum(t in FACE for t in tags) > 2: bad(n, "at most two faces")
        else: bad(n, f"{key} is not a command or a name in cast.txt")
    for c in chapters:
        for n, to in c["jumps"]:
            if to not in c["labels"]: bad(n, f"there is no label #{to} in this chapter")
        for n, k in c["answers"]:
            if not 2 <= k <= 3: bad(n, "a choice needs 2 or 3 answers")
    a, b = sum(not c["heart"] for c in chapters), sum(c["heart"] for c in chapters)
    if hero is None or not a: errors.append(f"{name}: needs a hero and a chapter")
    if b > a: errors.append(f"{name}: has more heart scenes than chapters")
    return a, b


if __name__ == "__main__":
    folder = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "assets", "story")
    people = cast(os.path.join(folder, "cast.txt"))
    total = [0, 0]
    for f in FILES:
        path = os.path.join(folder, f + ".txt")
        if not os.path.exists(path): errors.append(f"{f}.txt is missing"); continue
        for i, k in enumerate(check(path, people)): total[i] += k
    if errors: sys.exit("\n".join(errors))
    print(f"{total[0]} chapters and {total[1]} heart scenes OK")
