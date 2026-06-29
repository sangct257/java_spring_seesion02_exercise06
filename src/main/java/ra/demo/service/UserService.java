package ra.demo.service;

import ra.demo.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> findAllUsers();
    Optional<User> findUserById(Long id);
    User createUser(User user);
    User updateUser(Long id, User user);
    User deleteUserById(Long id);
}
