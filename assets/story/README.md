# Story mode

Every `.txt` file here is one career. You can fix a line or write a new scene without touching the code. The build stops with a clear message if a file has a mistake. To check before you upload: `python3 .github/check_story.py`.

## A career file

```
career: Mid | Say It Out Loud | One line that sells the story.
hero: hiraya

chapter: Four Things          <- four main chapters
scene: home | night           <- place, then an optional night or rain
narrator: A line with no speaker.
think: What the hero thinks.
lolo [smile, hop]: What Lolo Ising says.
> "First answer" | +2 | yes   <- 2 or 3 answers in a row: text, points, label to jump to
> "Second answer" | 0 | no
#yes                          <- a label
goto: end
#no
#end

heart: Dead Air               <- optional romance scenes, one after each main chapter
with: elio
```

| Line | What it does |
|:--|:--|
| `scene:` | On campus: `batok` `library` `field` `gate` `bbc` `carabao` `cofes` `campus` (covered walk) `room` (Batok Hall) `arena` (CSU Gymnasium) `stage` (the gym at the Nationals) `clinic`. Outside: `shop` `home` `street` `river` |
| `title:` | Shows a text card, such as "Two months later" |
| `enter:` `exit:` | Moves an avatar in or out. A speaker comes in without it. Three fit on screen |
| `fx:` | `shake` `confetti` `petals` |
| `if: bond 6 \| label` | Jumps when the bond (or `love` in a romance scene) is high enough |
| `match: Team \| our OVR \| their OVR \| early,mid,late \| won \| lost \| tip` | A match on the real match engine. Each loss gives +3 OVR on the next try |
| `ending:` | `best` or `romance`. Remembers the ending the player reached |

In the brackets after a name, in any order:

- **Face:** `calm` `smile` `laugh` `sad` `angry` `shock` `worry` `smirk` `cry` `tired` `shy` `fierce`. With two faces, the first sets the eyes and the second the mouth, so `[cry, laugh]` is happy tears.
- **Movement:** `hop` `shake` `nod` `lean` `sink` `pop`
- **Symbol:** `!` `sweat` `anger` `heart` `note` `dots` `zzz`

## The cast

`cast.txt` has one line per character.

| Number | Girl | Boy |
|:--|:--|:--|
| Hair style 0 to 7 | long, twin tails, bob, side ponytail, wavy, curtain bangs, buns, braid | spiky, side fringe, short, middle fringe, layered, topknot, quiff, long |

- **Hair colour 0 to 11:** black, dark brown, light brown, blond, red, pink, violet, blue, teal, silver, green, orange.
- **Eyes 0 to 6:** blue, brown, green, violet, amber, red, cyan. **Skin 0 to 4:** light to dark.
- **Extra 0 to 6:** none, glasses, headset, headband, hair clip or scar, earrings, beauty mark.

## House rules

- Original characters and teams only. No real players, members, staff or students, and no heroes from other games.
- The story takes place at Caraga State University. Use real places, but keep the events made up and friendly to the school. Do not draw the university seal or the Golden Paddlers sculpture.
- Write how people here talk: short lines, small details, jokes that belong to one person. Skip speeches and lessons.
- Chapter and scene counts unlock covers (`Loot.java`), so add new chapters at the end and keep the order.
- Everyone in a romance is an adult, 20 or older, with the age in `cast.txt`. Keep it sweet and respectful, and always give the player a friendly way to say no. No romance between a player and a coach or other staff.
- Romance scenes never give diamonds, tickets or cards, so players who skip them miss no gameplay reward.
- Keep a line under 170 characters so that it fits the text box.
