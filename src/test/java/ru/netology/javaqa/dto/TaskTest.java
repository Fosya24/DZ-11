package ru.netology.javaqa.dto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TaskTest {
    @Test
    public void simpleTaskMatchesTest() {
        Task simpleTask = new SimpleTask(123, "Купить Хлеб");
        boolean actual = simpleTask.matches("Хлеб");
        Assertions.assertTrue(actual);
    }

    @Test
    public void simpleTaskNotMatchesTest() {
        Task simpleTask = new SimpleTask(123, "Купить Хлеб");
        boolean actual = simpleTask.matches("Позвонить");
        Assertions.assertFalse(actual);
    }

    @Test
    public void epicMatchesTest() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        boolean actual = epic.matches("Яйца");
        Assertions.assertTrue(actual);
    }

    @Test
    public void epicNotMatchesTest() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        boolean actual = epic.matches("Сыр");
        Assertions.assertFalse(actual);
    }

    @Test
    public void meetingMatchesProjectTest() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );
        boolean actual = meeting.matches("Выкатка");
        Assertions.assertTrue(actual);
    }

    @Test
    public void meetingMatchesTopicTest() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );
        boolean actual = meeting.matches("Приложение");
        Assertions.assertTrue(actual);
    }

    @Test
    public void meetingNotMatchesTest() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );
        boolean actual = meeting.matches("вторник");
        Assertions.assertFalse(actual);
    }
}