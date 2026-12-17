# Schotten Totten (CLI) — LO02

A Java console implementation of **Schotten Totten**, supporting both the classic rules and the **Tactic Extension**, Human vs. Human or Human vs. AI gameplay, and game save/resume via Java Serialization.

---

## Prerequisites

* **Java 21** (or compatible JDK with pattern matching for `instanceof`)
* **IntelliJ IDEA** or standard `javac` / `java` CLI

---

## Running the Game

### From IntelliJ IDEA
1. Open the project in IntelliJ IDEA.
2. Run `projet_lo02_a26.Main`.

### From the Terminal
From the root of the project:

    # Compile
    javac -d out/production/Projet-LO02 $(find src -name "*.java")

    # Run
    java -cp out/production/Projet-LO02 projet_lo02_a26.Main

---

## Startup Menus

When you launch the program, you will be guided through the following prompts:

1. **New Game or Resume**
   * `1` — Start a new game
   * `2` — Resume a previously saved game from `save.ser` *(if no save file is found, a new game starts automatically)*
2. **Game Mode** *(New Game only)*
   * `1` — Human vs. Human
   * `2` — Human vs. Computer (AI)
3. **Computer Strategy** *(New Game only)*
   * `1` — Random
   * `2` — Smart
4. **Rules / Extension** *(New Game only)*
   * `1` — Without the Tactic Extension (6-card hands, Clan deck only)
   * `2` — With the Tactic Extension (7-card hands, Clan & Tactic decks)

---

## How to Play a Turn

At the start of your turn, the console displays:
* The current state of **Stones 1–9**, showing any owner and cards placed by each player.
* Your current **hand**, with each card labeled by its index (`0` to `hand size - 1`).

### Playing a Card
1. **Select a card** by entering its index in your hand (`0` – `6`).
   * **Save & Quit:** Enter `-1` at the card selection prompt to save the current state to `save.ser` and exit.
2. **Select a stone** (`1` – `9`).
   * *Note: `Ruses` cards resolve immediately and do not ask for a target stone up front.*
3. **Resolve Tactic effects** (if applicable):
   * **Elite Troops** (`Joker`, `Spy`, `ShieldBearer`, `Scout`): follow the prompts to choose a color (`GREEN`, `BLUE`, `RED`, `YELLOW`, `PURPLE`, `TAN`) and/or value.
   * **Combat Modes** (`BlindMansBluff`, `MudFight`): apply directly to the stone you played them on.
   * **Ruses** (`Banshee`, `Traiter`, `Strategist`, `Recruiter`): follow the prompts to pick a valid stone, card, or keep/discard action.
4. **Claiming Stones:** After your move is played, the game automatically checks and claims any stones you have won.
5. **Drawing a Card:**
   * In classic mode, you automatically draw from the Clan deck.
   * With the Tactic Extension enabled, choose which deck to draw from: `1` (Clan Deck) or `2` (Tactic Deck).

---

## Tactic Rules Reminder

* You **cannot** play a Tactic card if you have already played more Tactic cards than your opponent (`tacticsPlayedCount <= opponent.tacticsPlayedCount`).
* If you try to play a Tactic card while ahead in tactics played, the console will warn you and ask you to choose another card.
* Included Tactic cards:
  * **Elite Troops:** 2× `Joker`, `Spy`, `ShieldBearer`, `Scout` *(custom: always value `1`, chosen color)*
  * **Combat Modes:** `BlindMansBluff`, `MudFight`
  * **Ruses:** `Banshee`, `Traiter`, `Strategist`, `Recruiter`
  * **Custom:** `Mirror`

---

## Winning the Game

The first player to claim either:
* **5 stones total**, or
* **3 adjacent stones**

wins the game immediately.

---

## Save & Resume

* Typing `-1` when choosing a card during a human player's turn serializes the current `Game` instance to `save.ser` and exits.
* Launching the game again and choosing `2. Resume Saved Game` restores the exact turn number, players, hands, stones, decks, discard pile, and active rules.
