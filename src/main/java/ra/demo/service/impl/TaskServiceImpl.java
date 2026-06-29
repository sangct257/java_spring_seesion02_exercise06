package ra.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.model.Task;
import ra.demo.model.User;
import ra.demo.repository.TaskRepository;
import ra.demo.service.TaskService;
import ra.demo.service.UserService;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserService userService;

    @Override
    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task createTask(Task newTask) {
        // 1. Kiểm tra xem người được giao việc (assignedTo) có ID hợp lệ không
        if (newTask.getAssignedTo() == null || newTask.getAssignedTo().getId() == null) {
            return null;
        }

        // 2. Gọi sang UserService để tìm kiếm User theo ID truyền lên
        Long userId = newTask.getAssignedTo().getId();
        Optional<User> userOptional = userService.findUserById(userId);

        // 3. Nếu tìm thấy User, gán đầy đủ thông tin User đó cho Task và lưu lại
        if (userOptional.isPresent()) {
            newTask.setAssignedTo(userOptional.get()); // Điền đủ thông tin đối tượng User từ DB/List giả lập
            taskRepository.save(newTask); // Lưu vào Repo
            return newTask;
        }

        // Nếu không tìm thấy User, trả về null
        return null;
    }

    @Override
    public Task updateTask(Long id, Task task) {
        return taskRepository.update(id, task);
    }

    @Override
    public Task deleteTask(Long id) {
        return taskRepository.deleteById(id);
    }

}
