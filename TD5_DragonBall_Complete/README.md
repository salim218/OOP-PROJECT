# TD-TP 5 — Dragon Ball Edition


## Part 1 — Swing

### Interactive Calculator
- Dragon Ball-inspired orange/gold/blue custom theme.
- Graphics2D-painted title banner and Dragon Ball decorations.
- Addition, subtraction, multiplication, division, decimals, percentage, sign change, backspace and clear.
- Animated button press.
- Calculation history panel.

### Snake Game
- Dragon Ball-inspired arena, snake design and Dragon Ball collectibles, painted with Graphics2D.
- Arrow-key controls, scoring and collision detection.
- Progressive levels: speed increases every 50 points and obstacles are added at levels 2 and 3.
- Sound effects using the system beep.
- High score saved to `.dragonball_snake_highscore.txt` in the user's home folder.
- Pause and restart.

## Part 2 — JavaFX School Management
- Login interface (`admin` / `admin123`).
- Student registration, teacher management and grade management.
- CRUD: Add, Read, Update and Delete.
- TableView for each module.
- Grade validation (0–20) and checks that the student ID exists.


## Open and run in VS Code
1. Extract this ZIP.
2. Choose File → Open Folder.
3. Open the extracted `TD5_DragonBall_Complete` folder, the one that directly contains `pom.xml`.
4. Open Terminal → New Terminal and verify `mvn -version`.

Run Calculator:
```powershell
mvn clean compile
mvn exec:java "-Dexec.mainClass=com.lab5.CalculatorApp"
```

Run Snake:
```powershell
mvn clean compile
mvn exec:java "-Dexec.mainClass=com.lab5.SnakeGame"
```

Run JavaFX School Management:
```powershell
cd TD5-DragonBall_Complete
mvn clean javafx:run
```

Use the Maven command for JavaFX; do not use VS Code's plain Run Code button.

## Demo sequence
- Calculator: demonstrate 25 + 17, 8 × 6, 45 ÷ 5 and show history.
- Snake: collect Dragon Balls; reach 50 points to demonstrate Level 2; pause; continue; show high score.
- School system: login; add a student and a teacher; select/update/delete rows; add a grade for an existing student; update and delete a grade.


