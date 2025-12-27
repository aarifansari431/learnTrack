# Design Notes

## Why HashMap was used instead of Array or ArrayList

We used **HashMap** to store students, courses, and enrollments because it allows **fast access by unique IDs**.

- **Key:** ID of the student, course, or enrollment
- **Value:** The corresponding object

**Advantages over Array or ArrayList:**
1. **Fast lookup by ID** – `HashMap.get(id)` is much faster than searching through a list.
2. **Direct access without iteration** – You don’t need to loop through an array or list to find a specific student or course.
3. **Dynamic sizing** – Unlike arrays, HashMaps grow automatically as new entries are added.
4. **Unique keys** – Ensures that each student/course/enrollment has a unique ID.

Using a HashMap makes operations like **viewing, updating, or deactivating a student/course** efficient and clean.

---

## Where Static Members Were Used and Why

We used **static members** in a few places:

1. **ID Counters**
    - Example: `private static int studentIdCounter;`
    - Ensures unique IDs for all students/courses shared across all objects of the class.

2. **Scanner for Input** (optional)
    - Can be static so it’s accessible across different menu methods without passing it repeatedly.

**Reason:** Static members are shared across all instances, which is useful for counters and shared resources.

---

## Where Inheritance Was Used and What We Gained

We used **inheritance** for basic OOP design:

- Example: `Person` as a base class
    - `Student` extends `Person`
    - In the future, `Instructor` or `Admin` could also extend `Person`

**Benefits:**
- Avoids repeating common attributes like `name` and `email`
- Improves code reuse and readability
- Makes the system more extensible for future roles
- Simplifies maintenance

---
