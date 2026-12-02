package ma.insea.pfa.tasksapi.task;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TaskControllerTest {

    @Test
    void shouldReturnTwoExpectedTasks() {
        TaskService service = mock(TaskService.class);

        when(service.findAll()).thenReturn(List.of(
            new Task(1L, "Apprendre Spring Boot", false),
            new Task(2L, "Construire le pipeline", false)
        ));

        TaskController controller = new TaskController(service);

        List<Task> tasks = controller.getTasks();

        assertEquals(2, tasks.size());
        assertEquals("Apprendre Spring Boot", tasks.get(0).getTitle());
        assertEquals("Construire le pipeline", tasks.get(1).getTitle());
    }
}