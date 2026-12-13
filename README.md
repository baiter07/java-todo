# Desktop To-Do

A small Java Swing app that keeps your task list in a local SQLite database. Tasks appear in the order you added them. If two tasks have the same text, removing one leaves the other in place.

<details>
<summary>Preview the desktop interface</summary>
<br>
<img src="docs/preview.png" width="432" alt="The task list with four sample tasks, one selected row, the Add button and the Remove selected button">
</details>

## Run

Install JDK 21 or later and Maven 3.9 or later. Then run the following commands in a terminal.

```sh
git clone https://github.com/baiter07/java-todo.git
cd java-todo
mvn compile exec:java
```

Type a task and press **Enter** or click **Add**. To delete a task, select its row and click **Remove selected**. The app creates `todo.db` in the working directory. Start it from the same directory to reopen your list.

## Test

```sh
mvn test
```

The [test](src/test/java/rvt/TodoListTest.java) opens a temporary database, writes two identical tasks with a different task between them, and checks that deleting the last row leaves the first two in order. It runs without opening a window or touching your own list.

## Code

- [App](src/main/java/rvt/App.java) starts the application on Swing’s event dispatch thread.
- [UserInterface](src/main/java/rvt/UserInterface.java) handles input and refreshes the list after each change.
- [TodoList](src/main/java/rvt/TodoList.java) creates the table, saves tasks with JDBC and maps the selected row to a database ID before deletion.
