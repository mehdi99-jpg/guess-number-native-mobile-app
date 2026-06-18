# Random Number Guessing Game (Jeu de Hasard)

**Author:** HYNDI ELMEHDI  
**Paradigm:** Native Android Development (Java & XML Layouts)  

---

## 📱 Project Overview

This is an Android application that implements a classic **Random Number Guessing Game** (Jeu de Hasard). The system automatically generates a secret random number between **1 and 100**, and the user gets a maximum of **6 attempts** to guess it.

It features:
1. **Interactive Guess Input**: An input field (`EditText`) accepting only integer values.
2. **Dynamic Feedback**: Visual feedback guiding the user with indications (e.g., *"Number is greater"*, *"Number is smaller"*, or *"Congratulation!"*).
3. **Progress Tracking**: A horizontal `ProgressBar` and text display showing the round progress.
4. **History Log**: A scrollable `ListView` listing previous guesses and round history.
5. **Score Persistence**: A cumulative score counter that awards **+5 points** for each successfully won round.
6. **Round Management**: An `AlertDialog` popup when the game ends (Win or Loss) asking the user to start a *"New Round?"" (which resets attempts and chooses a new secret number) or *"Finish"* (which closes the app).
7. **Internationalization (i18n)**: Multi-language support (English and French translations).

---

## 📸 App Preview

Here is a screenshot of the application running in the emulator after a successful round:

![Application running in Pixel 7 Emulator](screenshot.png)

---

## 🛠️ Architectural Breakdown

The project follows a standard **Model-View-Controller (MVC)** architectural pattern:

```mermaid
flowchart TD
    %% Styling definitions
    classDef viewClass fill:#FFE0B2,stroke:#FB8C00,stroke-width:2px,color:#5D4037;
    classDef controllerClass fill:#E1BEE7,stroke:#8E24AA,stroke-width:2px,color:#4A148C;
    classDef modelClass fill:#C8E6C9,stroke:#388E3C,stroke-width:2px,color:#1B5E20;

    %% View Component Group
    subgraph View ["View (Layouts & Strings)"]
        V["activity_main.xml"]:::viewClass
        S["strings.xml (English & French translation)"]:::viewClass
    end

    %% Controller Component Group
    subgraph Controller ["Controller (App Coordinator)"]
        C["MainActivity.java"]:::controllerClass
    end

    %% Model Component Group
    subgraph Model ["Model (State & Game Logic)"]
        M["Secret Number Generator<br>Attempts Counter (6 Max)<br>Score persistence (+5 pts per win)<br>History log list"]:::modelClass
    end

    %% Architectural Flow Arrows
    V -->|User input & Button click| C
    C -->|Updates UI controls & Alert dialogs| V
    C -->|Evaluates guess & updates state| M
    M -->|Provides round status & list adapters| C
```

*(If your editor does not have a Mermaid plugin installed, here is the text-based architecture model):*

```text
    +-------------------------------------------------------+
    |           VIEW: User Interface & Resources            |
    |  - activity_main.xml (Layout controls)                |
    |  - strings.xml (EN / FR English/French translations)  |
    +---------------------------+---------------------------+
                                |
                                | 1. User Types Guess & Clicks OK
                                v
    +---------------------------+---------------------------+
    |            CONTROLLER: MainActivity.java              |<---+
    |  - Binds UI widgets to code variables via ID         |    |
    |  - Validates numeric string and handles exceptions    |    |
    |  - Orchestrates attempt tracking and round progress   |    |
    |  - Spawns Alert Dialogs for Win/Loss state            |    |
    +---------------------------+---------------------------+    |
                                |                                |
                                | 2. Checks Input Against Target | 3. Returns Game State
                                v                                |    & Guess Logs
    +---------------------------+---------------------------+    |
    |            MODEL: Game State & Variables              |----+
    |  - secret: Target random number (1-100)               |
    |  - nombreEssais: Attempt counter (Max 6)              |
    |  - scoreCumule: Cumulative score (+5 pts per win)     |
    |  - historique: String array list of guess logs        |
    +-------------------------------------------------------+
```

Here is how each component is mapped to the codebase:

*   **Model (Data & Logic)**:
    *   **Variables**: Stores the `secret` number, current attempts (`nombreEssais`), max allowed attempts (`nombreMaxEssais = 6`), cumulative score (`scoreCumule`), and a `List<String>` for the guess logs.
    *   **Business Logic**: Initializes new rounds using `1 + (int)(Math.random() * 100)` and evaluates user guesses against the secret number.
*   **View (User Interface)**:
    *   **Layout**: [activity_main.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/res/layout/activity_main.xml) structures the RelativeLayout, containing labels, input field, confirmation button, progress indicators, and the scrollable list.
    *   **Localized Strings**: Defined in separate resource folders:
        *   English (Default): [strings.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/res/values/strings.xml)
        *   French: [strings.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/res/values-fr/strings.xml)
*   **Controller (Intermediary)**:
    *   **Binding Coordinator**: [MainActivity.java](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/java/net/bdcc/jeuandroidapp/MainActivity.java) retrieves XML component references via `findViewById()`.
    *   **Event Handling**: Listens to clicks on the `buttonOK`, validates inputs, increments attempts, updates UI progress controls, prints logs to Logcat, displays alert dialogs using `AlertDialog.Builder`, and manages view transitions.

---

## 📂 Project Structure & Key Files Explained

Below is the explanation of each key file in this project, written to serve as an educational study guide.

---

### 1. Default Strings & Localization
We externalize all hardcoded strings into `res/values/strings.xml` to allow seamless translation.

*   **Default Strings (English):** [app/src/main/res/values/strings.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/res/values/strings.xml)
    ```xml
    <resources>
        <string name="app_name">Random Game</string>
        <string name="text_devinez">Guess</string>
        <string name="nombre_plus_grand">Number is greater</string>
        <string name="nombre_plus_petit">Number is smaller</string>
        <string name="bravo">Congratulation!</string>
        <string name="str_score">Score:</string>
        <string name="essai_numero">Round number:</string>
        <string name="str_nouvel_essai">New Round?</string>
    </resources>
    ```

*   **French Strings (Localized):** [app/src/main/res/values-fr/strings.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/res/values-fr/strings.xml)
    ```xml
    <resources>
        <string name="app_name">Jeu Hazard</string>
        <string name="text_devinez">Devinez</string>
        <string name="nombre_plus_grand">Nombre plus grand</string>
        <string name="nombre_plus_petit">Nombre plus petit</string>
        <string name="bravo">Bravo!</string>
        <string name="str_score">Score:</string>
        <string name="essai_numero">Essai Numéro:</string>
        <string name="str_nouvel_essai">Nouvel essai?</string>
    </resources>
    ```

---

### 2. User Interface Layout (View)
**File:** [app/src/main/res/layout/activity_main.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/res/layout/activity_main.xml)

Uses a `RelativeLayout` to align elements relative to one another or parent borders:
*   **Input Area**: `editTextNumber` with `android:inputType="number"` to ensure only integers can be written.
*   **Score Counter & Current Attempt**: `textViewScoreCumul` (top-right, shows cumulative score) and `textViewScore` (shows the attempt count).
*   **Progress Indicators**: A horizontal `ProgressBar` tracking guess limits, configured with `android:max="6"`.
*   **Clue Indicator**: `textViewIndication` showing whether the target is larger or smaller.
*   **Log Feed**: `lisViewHisto` rendering the scrollable list of guesses.

---

### 3. Controller & Application Logic (Java)
**File:** [app/src/main/java/net/bdcc/jeuandroidapp/MainActivity.java](file:///C:/Users/thinkpad/AndroidStudioProjects/RandomGame/app/src/main/java/net/bdcc/jeuandroidapp/MainActivity.java)

Implements the flow of the game:
*   **`initialisation()`**: Invoked when the app starts or a new round is requested. It picks a random number (`1 + (int)(Math.random() * 100)`), resets the attempt counter to `1`, clears input fields and guess history, and refreshes the ListView adapter.
*   **Guess Input Handling**: Parses the value from the EditText field. Highlights invalid strings using `Toast` notifications.
*   **Checking Logic**:
    *   If `number > secret`: sets indication label to *"Number is greater"* (or localized equivalent).
    *   If `number < secret`: sets indication label to *"Number is smaller"*.
    *   If `number == secret`: displays *"Congratulation!"*, increments `scoreCumule` by `5`, and presents an `AlertDialog` declaring success.
*   **Limit Handling**: If attempts reach `6` and the user hasn't guessed the number, the game launches an `AlertDialog` announcing **Game Over** and revealing the secret number.
*   **`retry()` Alert Dialog**: Built via `AlertDialog.Builder`. Clicking **OK** launches `initialisation()` to start a new game, while clicking **Finish** triggers `finish()` to exit the activity.

---

## 📈 Learnings & Skills Practiced
*   **Localized Resource Qualifiers**: Utilizing `values-fr/` directory to structure translations.
*   **Android Dialogs**: Spawning interactive popups via `AlertDialog` to interrupt flow and handle choices.
*   **Data Adaptation**: Mapping Java standard lists (`List<String>`) to view components using `ArrayAdapter`.
*   **Keyboard Management**: Using `requestFocus()` and layout rules like `adjustResize` to ensure views remain visible when the soft keyboard is open.
*   **Logging**: Utilizing `Log.i` to write diagnostic round summaries to Logcat.
