# Hero roster

`heroes.json` is the whole draft roster. Every hero here is original to Road of Immortals. **Add only heroes you made up yourself**: no names, skills or art from MLBB or any other game.

To add a hero, copy a line and change it:

| Field | Values |
|---|---|
| `name` | Unique, up to 10 letters |
| `role`, `alt` | Main and second role: `EXP`, `Jungle`, `Mid`, `Gold`, `Roam` |
| `type` | `Tank`, `Fighter`, `Assassin`, `Mage`, `Marksman`, `Support` (decides counters and the icon symbol) |
| `damage` | `Physical` or `Magic` |
| `early`, `mid`, `late` | Strength in each phase, 1 to 10. Keep the total near 20 |
| `skills` | Three skill names, the last one is the ultimate |

**Icons:** the game draws one for every hero. To use your own art, add a square image named after the hero in lowercase, such as `sigwa.png` or `sigwa.jpg` (256×256 is enough).

The build stops with a message if a line has a mistake, so a broken roster never reaches players. Keep at least 30 heroes.
