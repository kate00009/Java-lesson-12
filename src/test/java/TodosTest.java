import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(555, "Выкатка 3й версии приложения", "Приложение НетоБанка", "Во вторник после обеда");

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void SearchQuery() {
        SimpleTask simpleTask = new SimpleTask(5, "Записаться к врачу");

        String[] subtasks = {"Сыр", "Деньги", "Изюм"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(555, "Домашнее задание Наследование и расширяемость систем", "Обучение на QA-инженера", "Понедельник день");

        Todos todos = new Todos();

        boolean expectedSimpleTaskFalse = false;
        boolean actualSimpleTaskFalse = simpleTask.matches("инженер");
        Assertions.assertEquals(expectedSimpleTaskFalse, actualSimpleTaskFalse);

        boolean expectedSimpleTaskTrue = true;
        boolean actualSimpleTaskTrue = simpleTask.matches("врачу");
        Assertions.assertEquals(expectedSimpleTaskTrue, actualSimpleTaskTrue);

        boolean expectedEpicFalse = false;
        boolean actualEpicFalse = epic.matches("инженер");
        Assertions.assertEquals(expectedEpicFalse, actualEpicFalse);

        boolean expectedEpicTrue = true;
        boolean actualEpicTrue = epic.matches("Изюм");
        Assertions.assertEquals(expectedEpicTrue, actualEpicTrue);

        boolean expectedMeetingFalse = false;
        boolean actualMeetingFalse = meeting.matches("перец");
        Assertions.assertEquals(expectedMeetingFalse, actualMeetingFalse);

        boolean expectedMeetingTrue = true;
        boolean actualMeetingTrue = meeting.matches("инженер");
        Assertions.assertEquals(expectedMeetingTrue, actualMeetingTrue);

        boolean expectedMeetingTrue2 = true;
        boolean actualMeetingTrue2 = meeting.matches("систем");
        Assertions.assertEquals(expectedMeetingTrue2, actualMeetingTrue2);
    }

    @Test
    public void SearchResult() {
        SimpleTask simpleTask = new SimpleTask(5, "Купить сиденье");

        String[] subtasks = {"карты", "деньги", "2 ствола"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(555, "Домашнее задание Наследование и расширяемость систем", "Обучение на QA-инженера", "Понедельник день");

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        todos.setQuery("день");

        Task[] expected = {simpleTask, epic};
        Task[] actual = todos.search();
        Assertions.assertArrayEquals(expected, actual);
    }
}
