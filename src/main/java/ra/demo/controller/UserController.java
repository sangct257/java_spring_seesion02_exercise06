package ra.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.User;
import ra.demo.service.impl.UserServiceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @Autowired
    private UserServiceImpl userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(@RequestParam(value = "search", required = false) String search) {
        List<User> users = userService.findAllUsers();
        if (search != null && !search.trim().isEmpty()) {
            users = users.stream()
                    .filter(user -> user.getUsername().toLowerCase().contains(search.toLowerCase().trim()))
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable("id") Long id) {
        Optional<User> userOptional = userService.findUserById(id);
        if (userOptional.isPresent()) {
            return ResponseEntity.ok(userOptional.get()); // HTTP Status 200 OK
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy người dùng với ID = " + id); // HTTP Status 404 Not Found
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User newUser) {
        User createdUser = userService.createUser(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser); // HTTP Status 201 Created
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable("id") Long id, @RequestBody User updatedUser) {
        User result = userService.updateUser(id, updatedUser);
        if (result != null) {
            return ResponseEntity.ok(result); // HTTP Status 200 OK
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cập nhật thất bại: Không tìm thấy người dùng với ID = " + id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id") Long id) {
        User result = userService.deleteUserById(id);
        if (result != null) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // HTTP Status 204 No Content
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Xóa thất bại: Không tìm thấy người dùng với ID = " + id);
    }
}
