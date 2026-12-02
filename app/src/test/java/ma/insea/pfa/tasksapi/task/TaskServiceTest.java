package ma.insea.pfa.tasksapi.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class TaskServiceTest {

    @Autowired
    private TaskService service;

    @Autowired
    private TaskRepository repository;

    @BeforeEach
    void clearDatabase() {
        repository.deleteAll();
    }

    @Test
    void shouldCreateTask() {
        Task created = service.create(
            new Task(null, "Tester le service", false)
        );

        assertNotNull(created.getId());
        assertTrue(repository.findById(created.getId()).isPresent());
    }

    @Test
    void shouldFindTaskById() {
        Task created = service.create(
            new Task(null, "Chercher une tâche", false)
        );

        Task found = service.findById(created.getId()).orElseThrow();

        assertEquals("Chercher une tâche", found.getTitle());
    }

    @Test
    void shouldUpdateTask() {
        Task created = service.create(
            new Task(null, "Ancien titre", false)
        );

        Task updated = service.update(
            created.getId(),
            new Task(null, "Nouveau titre", true)
        ).orElseThrow();

        assertEquals("Nouveau titre", updated.getTitle());
        assertTrue(updated.isCompleted());
    }

    @Test
    void shouldDeleteTask() {
        Task created = service.create(
            new Task(null, "À supprimer", false)
        );

        assertTrue(service.delete(created.getId()));
        assertTrue(service.findById(created.getId()).isEmpty());
        assertFalse(service.delete(999L));
    }
}