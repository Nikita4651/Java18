import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TasksTest {

    @Test
    void test1() {
        SimpleTask task = new SimpleTask(1, "Купить продукты");
        assertFalse(task.matches("кофе"));
        assertFalse(task.matches("сыр"));
    }

    @Test
    void test2() {
        String[] subtasks = {"Купить кофе", "Купить сыр", "Купить комбикорм"};
        Epic epic = new Epic(2, subtasks);
        assertTrue(epic.matches("кофе"));
        assertTrue(epic.matches("комбикорм"));
        assertFalse(epic.matches("яблоки"));
    }

    @Test
    void test3() {
        Meeting meeting = new Meeting(
                3,
                "Планирование",
                "Проект",
                "Завтра в 10:00"
        );
        assertTrue(meeting.matches("Планирование"));
        assertTrue(meeting.matches("Проект"));
        assertFalse(meeting.matches("завтрак"));
    }

    @Test
    void test4() {
        Task task1 = new Task(1);
        Task task2 = new Task(1);
        assertEquals(task1.hashCode(), task2.hashCode());
    }

    @Test
    void test5() {
        Task task1 = new Task(1);
        Task task2 = new Task(2);
        assertNotEquals(task1.hashCode(), task2.hashCode());
    }

    @Test
    void test6() {
        Task task = new Task(42);
        int hash = task.hashCode();

        for (int i = 0; i < 10; i++) {
            assertEquals(hash, task.hashCode());
        }
    }
    @Test
    void test7() {
        Task task = new Task(1);
        assertTrue(task.equals(task));
    }

    @Test
    void test8() {
        Task task = new Task(1);
        assertFalse(task.equals(null));
    }

    @Test
    void test9() {
        Task task = new Task(1);
        Object other = new Object();
        assertFalse(task.equals(other));
    }

    @Test
    void test10() {
        Task task1 = new Task(1);
        Task task2 = new Task(1);
        assertTrue(task1.equals(task2));
        assertTrue(task2.equals(task1));
    }

    @Test
    void test11() {
        Task task1 = new Task(1);
        Task task2 = new Task(2);
        assertFalse(task1.equals(task2));
        assertFalse(task2.equals(task1));
    }
}


