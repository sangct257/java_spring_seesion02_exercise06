package ra.demo.service;

import ra.demo.model.Task;

import java.util.List;

public interface TaskService {
    List<Task> findAllTasks();
    Task createTask(Task task);
    Task updateTask(Long id, Task task);
    Task deleteTask(Long id);
}
