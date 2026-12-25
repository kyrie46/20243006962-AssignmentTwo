# 20243006962-AssignmentTwo — Whack-A-Mole

COMPX202 Mobile Computing and Software Architecture Assignment Two.

## Features

- Main screen with `Play Game` and `Leaderboard` buttons.
- 30-second Whack-a-Mole game with a 3 × 3 mole grid.
- Random mole appearance and click-to-score gameplay.
- Timer and score displayed during the game.
- Player name input and six avatar colour choices after the game.
- Top five leaderboard records sorted by score.
- Leaderboard data persists with `SharedPreferences`.

## Required classes

- `MainActivity`
- `GameActivity`
- `PlayerActivity`
- `LeaderboardActivity`
- `Mole`
- `Player`
- `GameLogic`
- `Leaderboard`

## Required IDs

- Main: `img_wackamole_banner`, `btn_play_game`, `btn_leaderboard`
- Game: `tv_timer_text`, `tv_score_text`, `iv_without_mole_01` to `iv_without_mole_09`
- Player: `tv_playerscore`, `et_playername`, `rg_avatar`, `btn_submit`
- Leaderboard: `iv_leaderboard_avatar1` to `iv_leaderboard_avatar5`, `tv_leaderboard_name1` to `tv_leaderboard_name5`, `tv_leaderboard_score1` to `tv_leaderboard_score5`

## Requirements

- JDK 17
- Android SDK Platform 34
- Android Build-Tools 34.0.0 or newer
- Android Studio Hedgehog (2023.1.1) or newer is recommended

## Run in Android Studio

1. Open Android Studio.
2. Select `File > Open`.
3. Choose this project folder.
4. Wait for Gradle sync.
5. Select an emulator or connected device and click `Run`.

## Run from command line

```bash
./gradlew assembleDebug
```

If your default `java` is Java 11, set `JAVA_HOME` to a JDK 17 installation first. The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

The `reference-images/` folder contains assignment diagrams and screenshots for documentation only; it is not required by the Android build.

## Git/GitLab submission

Create a remote repository named:

```text
20243006962-AssignmentTwo
```

Then run:

```bash
git remote add origin https://github.com/<your-username>/20243006962-AssignmentTwo.git
git branch -M main
git push -u origin main
```

Finally, paste the repository URL into Canvas.
