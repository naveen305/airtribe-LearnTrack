# Design Notes

## 1. Why `ArrayList` Instead of Arrays?
- **Dynamic sizing**: In LearnTrack, the number of students, courses, and enrollments grows at runtime as admins add records. Standard Java arrays have a fixed length once created, whereas `ArrayList` automatically resizes as elements are added or removed.
- **Built-in operations**: `ArrayList` provides convenient methods like `add()`, `remove()`, `size()`, and `isEmpty()`, keeping service classes clean and readable without manual array copying or index tracking.

## 2. Where Static Members Are Used and Why
- **`IdGenerator` (`src/com/airtribe/learntrack/util/IdGenerator.java`)**: Uses `private static int` counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`, `trainerIdCounter`) and `public static` methods (`getNextStudentId()`, etc.). ID generation is a shared, stateless-per-instance concern across the entire application, so `static` ensures every new entity gets a unique, monotonically increasing ID without instantiating `IdGenerator`.
- **`InputValidator` (`src/com/airtribe/learntrack/util/InputValidator.java`)**: Uses `static` validation helpers since they operate purely on their arguments and hold no instance state.
- **`Main` (`src/com/airtribe/learntrack/ui/Main.java`)**: Holds `static` service instances so all menu helper methods invoked from `public static void main` share the same in-memory data store.

## 3. Where Inheritance Is Used and What We Gained
- **`Person` -> `Student` and `Trainer`**: Both `Student` and `Trainer` share common identity attributes (`id`, `firstName`, `lastName`, `email`) and behavior (`getDisplayName()`).
- **Benefits**:
  - **Code reuse**: Common fields, constructors (invoked via `super(...)`), and getters/setters live once in `Person`.
  - **Polymorphism**: `Student` and `Trainer` override `getDisplayName()` to format their names with role-specific details (batch or specialization), allowing callers to treat them uniformly as `Person` while still getting specialized behavior.
