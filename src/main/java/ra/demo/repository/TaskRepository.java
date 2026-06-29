package ra.demo.repository;

import org.springframework.stereotype.Repository;
import ra.demo.model.Task;
import ra.demo.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();

    public TaskRepository(UserRepository userRepository) {
        List<User> users = userRepository.findAll();

        // Hardcode ít nhất 10 task liên kết với các User trên
        for (long i = 1; i <= 10; i++) {
            User assignedUser = users.get((int) (i % users.size())); // Phân bổ đều user
            tasks.add(new Task(
                    i,
                    "Task Title " + i,
                    "Description for task " + i,
                    i % 2 == 0 ? "high" : "low",
                    assignedUser
            ));
        }
    }

    public  void save(Task task) {
        tasks.add(task);
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public Task update(Long id, Task updatedTask) {
        Optional<Task> taskOptional = findById(id);
        if (taskOptional.isPresent()) {
            Task existingTask = taskOptional.get();
            existingTask.setTitle(updatedTask.getTitle());
            existingTask.setDescription(updatedTask.getDescription());
            existingTask.setPriority(updatedTask.getPriority());
            if (updatedTask.getAssignedTo() != null) {
                existingTask.setAssignedTo(updatedTask.getAssignedTo());
            }
            return existingTask;
        }
        return null;
    }

    public Task deleteById(Long id) {
        Optional<Task> taskOptional = findById(id);
        if (taskOptional.isPresent()) {
            Task taskToDelete = taskOptional.get();
            tasks.remove(taskToDelete);
            return taskToDelete;
        }
        return null;
    }
}
