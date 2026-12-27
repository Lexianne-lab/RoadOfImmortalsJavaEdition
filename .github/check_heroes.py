"""Stops the build with a clear message if assets/heroes/heroes.json has a mistake."""
import json, sys

ROLES = {"EXP", "Jungle", "Mid", "Gold", "Roam"}
TYPES = {"Tank", "Fighter", "Assassin", "Mage", "Marksman", "Support"}
try:
    heroes = json.load(open("assets/heroes/heroes.json", encoding="utf-8"))
except ValueError as e:
    sys.exit(f"heroes.json is not valid JSON: {e}")
errors, seen = [], set()
for i, h in enumerate(heroes, 1):
    name = h.get("name")
    who = f"hero {i} ({name})"
    if not isinstance(name, str) or not name or len(name) > 12: errors.append(f"{who}: name must be 1 to 12 letters")
    elif name.lower() in seen: errors.append(f"{who}: duplicate name")
    seen.add(str(name).lower())
    if h.get("role") not in ROLES or h.get("alt") not in ROLES: errors.append(f"{who}: role and alt must be one of {sorted(ROLES)}")
    if h.get("type") not in TYPES: errors.append(f"{who}: type must be one of {sorted(TYPES)}")
    if h.get("damage") not in ("Physical", "Magic"): errors.append(f"{who}: damage must be Physical or Magic")
    for p in ("early", "mid", "late"):
        if type(h.get(p)) is not int or not 1 <= h[p] <= 10: errors.append(f"{who}: {p} must be a whole number from 1 to 10")
    s = h.get("skills")
    if not isinstance(s, list) or len(s) != 3 or not all(isinstance(x, str) and x for x in s): errors.append(f"{who}: needs exactly 3 skill names")
beats = {h.get("name"): h.get("beats") for h in heroes}
for name, b in beats.items():
    if not isinstance(b, list) or len(set(map(str, b))) != 3 or len(b) != 3: errors.append(f"{name}: beats needs exactly 3 different heroes"); continue
    for x in b:
        if x not in beats or x == name: errors.append(f"{name}: beats has an unknown hero or itself: {x}")
        elif name in (beats[x] or []): errors.append(f"{name} and {x} can't both beat each other")
    if not any(name in (o or []) for o in beats.values()): errors.append(f"{name}: no hero beats it")
if len(heroes) < 30: errors.append(f"only {len(heroes)} heroes, the draft needs at least 30")
if errors: sys.exit("\n".join(errors))
print(f"{len(heroes)} heroes OK")
