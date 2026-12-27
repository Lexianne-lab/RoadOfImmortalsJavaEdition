# Hero roster

`heroes.json` is the whole draft roster. Every hero here is original to Road of Immortals. **Add only heroes you made up yourself**: no names, skills or art from MLBB or any other game.

To add a hero, copy a line and change it:

| Field | Values |
|---|---|
| `name` | Unique, up to 10 letters |
| `role`, `alt` | Main and second role: `EXP`, `Jungle`, `Mid`, `Gold`, `Roam` |
| `type` | `Tank`, `Fighter`, `Assassin`, `Mage`, `Marksman`, `Support` (decides the icon symbol, the border color and the attack) |
| `damage` | `Physical` or `Magic` |
| `early`, `mid`, `late` | Strength in each phase, 1 to 10. Keep the total near 20 |
| `skills` | Three skill names, the last one is the ultimate |
| `beats` | The three heroes this one counters. Two heroes can't counter each other, and every hero needs at least one that beats it, so put a new hero in another hero's list too |

**Avatars:** each hero has a square picture named after them in lowercase, such as `sigwa.webp` (192×192; `.png` and `.jpg` work too). Keep the face in the middle, a little above the center: the map cuts a circle around it. The pictures were generated with Canva's AI from our own descriptions. The game adds the border and the badge in the color of the `type`. A hero without a picture gets a drawn emblem.

The build stops with a message if a line has a mistake, so a broken roster never reaches players. Keep at least 30 heroes.
