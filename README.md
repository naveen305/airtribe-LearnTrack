# LearnTrack

LearnTrack is a console-based **Student & Course Management System** built with Core Java. It allows administrators to manage **Students**, **Courses**, and **Enrollments** using an in-memory `ArrayList`-backed architecture.

## Features
- **Student Management**: Add students (with or without email), view all students, search by ID, update details, and deactivate students.
- **Course Management**: Add courses, view all courses, and activate or deactivate courses.
- **Enrollment Management**: Enroll active students in active courses, view enrollments for a student, and mark enrollments as `COMPLETED` or `CANCELLED`.
- **Graceful Error Handling**: Custom exceptions (`EntityNotFoundException`, `InvalidInputException`) and safe input parsing prevent crashes on invalid input.

## Project Structure
```text
src/com/airtribe/learntrack/
├── entity/       # Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
├── exception/    # EntityNotFoundException, InvalidInputException
├── service/      # StudentService, CourseService, EnrollmentService
├── ui/           # Main (console menu UI)
└── util/         # IdGenerator, InputValidator
docs/
├── Setup_Instructions.md
├── JVM_Basics.md
└── Design_Notes.md
```

## How to Compile and Run
From the project root directory:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```

## Documentation
- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)
