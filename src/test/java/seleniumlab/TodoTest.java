package seleniumlab;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import seleniumlab.pages.TodoPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TodoTest extends BrowserTest {
    private static final String COMPLETE = "All tasks completed! Great work!";

    @Test
    @DisplayName("1. Отметить пять задач и добавить шестую")
    void completesAndAddsTasks() {
        TodoPage todo = new TodoPage(driver, wait);
        todo.open();

        assertEquals("Sample To-Do App", todo.heading());
        todo.waitForTaskCount(5);
        checkStatus(todo, "You have 5 of 5 tasks remaining.");

        for (int i = 1; i <= 5; i++) {
            checkTaskState(todo, i, false);
            todo.toggleTask(i);
            checkTaskState(todo, i, true);
            if (i < 5) {
                checkStatus(todo, "You have " + (5 - i) + " of 5 tasks remaining.");
            } else {
                checkCompletedStatus(todo);
            }
        }

        String newTask = "Write Selenium tests";
        todo.addTask(newTask);
        todo.waitForTaskCount(6);
        assertEquals(newTask, todo.taskText(6));
        checkTaskState(todo, 6, false);
        checkStatus(todo, "You have 1 of 6 tasks remaining.");

        todo.toggleTask(6);
        checkTaskState(todo, 6, true);
        checkCompletedStatus(todo);
    }

    private void checkTaskState(TodoPage todo, int number, boolean completed) {
        assertEquals(completed, todo.isTaskChecked(number), "Состояние флажка у задачи " + number);
        assertEquals(completed, todo.isTaskCrossedOut(number), "Зачёркивание текста задачи " + number);
    }

    private void checkStatus(TodoPage todo, String expected) {
        assertEquals(expected, todo.statusTextAfterUpdate(expected));
    }

    private void checkCompletedStatus(TodoPage todo) {
        checkStatus(todo, COMPLETE);
        assertEquals("#22c55e", todo.statusColor());
    }
}
