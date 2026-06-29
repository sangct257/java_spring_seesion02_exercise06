package ra.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.Task;
import ra.demo.service.impl.TaskServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {
    @Autowired
    private TaskServiceImpl taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(value = "search", required = false) String search) {
        List<Task> tasks = taskService.findAllTasks();

        if (search != null && !search.trim().isEmpty()) {
             tasks = tasks.stream()
                    .filter(task -> task.getTitle().toLowerCase().contains(search.toLowerCase().trim()))
                    .collect(Collectors.toList());
        }

        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task newTask) {
        Task createdTask = taskService.createTask(newTask);

        // Nếu tạo thành công (Tìm thấy User hợp lệ)
        if (createdTask != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(createdTask); // Trả về mã 201 Created
        }

        // Nếu thất bại (Không tìm thấy User)
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Lỗi: Người được giao việc (User ID) không tồn tại trên hệ thống!"); // Trả về mã 400 Bad Request
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable("id") Long id, @RequestBody Task updatedTask) {
        Task result = taskService.updateTask(id, updatedTask);

        if (result != null) {
            return ResponseEntity.ok(result); // Trả về 200 OK kèm dữ liệu đã sửa
        }

        // Trả về 404 Not Found kèm lời nhắn nếu không tìm thấy ID để sửa
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cập nhật thất bại: Không tìm thấy Task với ID = " + id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable("id") Long id) {
        Task result = taskService.deleteTask(id);

        if (result != null) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Trả về 204 No Content (Thành công nhưng không kèm Body)
        }

        // Trả về 404 Not Found nếu không tìm thấy ID để xóa
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Xóa thất bại: Không tìm thấy Task với ID = " + id);
    }
}
