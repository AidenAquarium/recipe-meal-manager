# Recipe and Meal Utilities
A desktop application for managing recipes and meals, with tools for searching, inventory, tracking, and conversion utilities.

*This project was completed as a course assignment in Fall 2024 by a group of five students, myself included. It simulated an agile development environment using SCRUM, with version control and 100–125 person-hours logged per 2-week sprint.*

---

## Features
- Recipe and Meal Management: Create, edit, and organize recipes and meals.
- Search Functionality: Find recipes or meals based on ingredients with include/exclude filters
- Shopping List Generation: Automatically generate shopping lists tailored to serving sizes.
- Process Viewer: Plan cooking steps with timing based on desired finish times.
 - Inventory Tracking: Track ingredients, update stock when preparing recipes.
 - Conversion Tools: Built-in calorie calculator and unit converter for accurate measurements.
 - Customizable Shortcuts & Preferences: Personalize keyboard shortcuts and units throughout the application.

 ---

 ## Technical Highlights
 - Agile Workflow: Implemented in 2-week SCRUM sprints with peer-reviewed commits.
 - Comprehensive GUI: Intuitive interface for recipe, meal, and inventory management.
 - Step Management: Supports reordering, timing, and pairing for each recipe step.
 - Data Handling: Supports saving/loading recipes and meals for persistent storage.
 - Automated Calculations: Scales ingredient quantities based on servings; calculates start times for cooking steps.
- Extensible Utility Tools: Unit conversion handles weight-to-volume conversions; calorie converter supports nutritional calculations.

---

## Project Structure
```
huffman/
├── doc/ # Documentation
├── src/ # Source code
│ ├── gui/ # All GUI elements
│ ├── icons/ # Any necessary icons
│ ├── testing/ # Unit tests
│ ├── UserGuides/ # User Guide
│ ├── utilities/ # Utils used in unit converter and calorie converter
└── README.md
```

---

## Setup and Usage

### Requirements
- Java 21 or Newer
- A terminal or command prompt

### Compile
From the project root (recipe-meal-manager-main/) run: <br>
```javac -d bin (Get-ChildItem -Recurse src -Exclude *Test.java -Filter *.java).FullName```

### Run
After compiling, run the program with: <br>
```java -cp "bin;src" drivers.Launcher```
