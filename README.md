# Iterator Pattern - Ring Structure

## Overview

This project demonstrates the **Iterator Design Pattern** using a circular data structure called a *Ring*. The application allows traversal of elements in a circular manner without exposing the internal structure of the collection.

---

## Design Pattern Used

### Iterator Pattern

The Iterator pattern provides a way to access elements of a collection sequentially without exposing its underlying representation.

In this project:
- A custom collection (`Ring`) stores elements
- An iterator (`RingIterator`) is used to traverse the collection
- The traversal is circular (loops continuously)

---

## Class Structure

| Role | Class |
|------|------|
| Collection Interface | `SimpleCollection` |
| Concrete Collection | `Ring` |
| Iterator | `RingIterator` |
| Data Holder | `Node` |
| Entry Point | `Main` |

---

## How It Works

1. Elements are added to the `Ring` collection.
2. The `Ring` maintains a circular linked list structure.
3. The last node points back to the first node.
4. The `RingIterator` is used to traverse the elements.
5. The iteration continues indefinitely due to the circular structure.
6. The client code controls when to stop the iteration.

---

## Features

- Circular linked list implementation
- Infinite iteration using iterator
- Separation between collection and traversal logic
- Simple and clean design

---

## Technologies Used

- Java
- Maven

---

## How to Run

1. Open the project in IntelliJ IDEA (or any Java IDE)
2. Ensure Maven dependencies are loaded
3. Run the `Main.java` file

---

## Example Output

```text
1
2
3
4
1
2
3
4
1
2