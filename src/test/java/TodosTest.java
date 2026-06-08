import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodosTest {

    @Test
    void test1() {
        SimpleTask simpleTask = new SimpleTask(5, "1");
        String[] subtasks = {"2", "3", "4"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(555, "5", "6", "7");

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    void test2() {
        Todos todos = new Todos();
        SimpleTask task1 = new SimpleTask(1, "Сделать ДЗ");
        SimpleTask task2 = new SimpleTask(2, "не делать");
        todos.add(task1);
        todos.add(task2);

        Task[] result = todos.search("ДЗ");
        Task[] expected = {task1};
        assertArrayEquals(expected, result);
    }

    @Test
    void test3() {
        Todos todos = new Todos();
        String[] subtasks1 = {"1", "2"};
        Epic epic1 = new Epic(1, subtasks1);
        String[] subtasks2 = {"3"};
        Epic epic2 = new Epic(2, subtasks2);
        todos.add(epic1);
        todos.add(epic2);

        Task[] result = todos.search("2");
        Task[] expected = {epic1};
        assertArrayEquals(expected, result);
    }

    @Test
    void test4() {
        Todos todos = new Todos();
        Meeting meeting1 = new Meeting(1, "1", "2", "3");      // содержит "2" в project
        Meeting meeting2 = new Meeting(2, "11", "22", "33");  // тоже содержит "2" (в "22")
        todos.add(meeting1);
        todos.add(meeting2);

        Task[] result = todos.search("2");
        Task[] expected = {meeting1, meeting2};
        assertArrayEquals(expected, result);
    }

    @Test
    void test5() {
        Todos todos = new Todos();
        todos.add(new SimpleTask(1, "Задача 1"));
        todos.add(new Epic(2, new String[]{"2"}));

        Task[] result = todos.search("3");
        Task[] expected = {};
        assertArrayEquals(expected, result);
    }
}
