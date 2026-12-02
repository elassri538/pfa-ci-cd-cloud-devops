package ma.insea.pfa.tasksapi.task;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    @Transactional
    public Task create(Task input) {
        Task created = new Task(
            null,
            input.getTitle(),
            input.isCompleted()
        );
        return taskRepository.save(created);
    }

    @Transactional
    public Optional<Task> update(Long id, Task input) {
        return taskRepository.findById(id)
            .map(existing -> {
                existing.setTitle(input.getTitle());
                existing.setCompleted(input.isCompleted());
                return taskRepository.save(existing);
            });
    }

    @Transactional
    public boolean delete(Long id) {
        if (!taskRepository.existsById(id)) {
            return false;
        }

        taskRepository.deleteById(id);
        return true;
    }
}