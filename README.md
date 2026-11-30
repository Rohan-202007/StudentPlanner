# StudentPlanner

StudentPlanner is a Java-based productivity application that helps students organize assignments, study sessions, gym schedules, and personal activities in one place.

## The Problem

Students often manage assignments, studying, workouts, and personal commitments across multiple apps, calendars, and notes. This makes it difficult to stay organized and keep track of deadlines.

StudentPlanner provides a simple way to manage tasks and monitor progress toward completing them.

## How It Works

Users can create tasks, assign categories, set due dates, mark tasks as completed, delete tasks, and track overall progress.

The application stores tasks locally so they persist between sessions, allowing users to save their schedules and continue where they left off.

The original project plan was to build a graphical user interface (GUI). For the MVP, the project was implemented as a terminal-based application so the core planning and task-management functionality could be completed reliably. A future version of the project will expand the planner into a full GUI application with a more user-friendly interface.

The application also includes a recommendation system that provides workload suggestions based on unfinished tasks.

## Tech Stack

- Java
- Java Collections Framework
- Java File I/O
- Local file storage
- Git
- GitHub

## Setup Instructions

Clone the repository:

```bash
git clone https://github.com/Rohan-202007/StudentPlanner.git
```

Move into the project directory:

```bash
cd StudentPlanner
```

Compile the project:

```bash
javac src/*.java
```

Run the application:

```bash
java -cp src Main
```

## Example Usage

Add a task:

```text
1
Physics Homework
Assignment
2026-11-10
```

View tasks:

```text
1. Physics Homework | Assignment | Due: 2026-11-10 | Incomplete
```

Complete a task:

```text
Task completed.
```

Get a recommendation:

```text
Recommendation:
Focus on completing assignments first.
```

## Features

### MVP Features

- Add tasks
- View tasks
- Complete tasks
- Delete tasks
- Due dates
- Progress tracking
- Save and load tasks

### Additional Feature

- Recommendation engine for workload management

## Roadmap

- [x] Set up GitHub repository and project structure
- [x] Create task model
- [x] Build task management system
- [x] Add task completion tracking
- [x] Add due dates
- [x] Add task deletion
- [x] Implement persistent file storage
- [x] Build progress tracking
- [x] Implement recommendation engine
- [ ] Mobile notifications
- [ ] Graphical user interface (GUI)
- [ ] Google Calendar integration
- [ ] Productivity analytics dashboard
- [ ] Recurring tasks
- [ ] Long-term goal tracking

## Demo

YouTube video link goes here

## Author

Rohan Ethiraj
