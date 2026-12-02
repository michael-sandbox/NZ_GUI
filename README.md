# Java Swing Learning Project

An **educational repository** created to practice and refresh the core concepts of **Java Swing** and desktop GUI development. The project is built step-by-step using a clean, object-oriented approach, focusing on container hierarchies, layout managers, custom 2D graphics, and modern event handling with **Lambda expressions**.

## Current Features
- Full-screen `JFrame` window with a custom application and taskbar icon.
- **Interactive Trivia Quiz:** Question header paired with a 2×2 `GridLayout` of `JRadioButton` options grouped via `ButtonGroup` and styled with custom `Graphics2D` circular icons.
- **Answer Validation & Timed Feedback:** Submit button powered by a Lambda expression that validates the selected answer and displays an auto-hiding feedback message using a `javax.swing.Timer`.
- **Dynamic View Switching:** Clicking **"New Zealand"** hides the quiz interface to display a scaled image in the center container, while the dedicated **`X`** button closes the image and restores the quiz.