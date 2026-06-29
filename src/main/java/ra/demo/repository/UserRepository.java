package ra.demo.repository;

import org.springframework.stereotype.Repository;
import ra.demo.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {
    private List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1L, "nguyenvana", "ana@gmail.com", "ADMIN"));
        users.add(new User(2L, "tranvanb", "lethi@gmail.com", "MEMBER"));
        users.add(new User(3L, "lethic", "vanb@gmail.com", "MEMBER"));
    }

    public List<User> findAll() {
        return users;
    }

    public Optional<User> findById(Long id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst();
    }

    public void save(User user) {
        users.add(user);
    }

    public User update(Long id, User updatedUser) {
        Optional<User> userOptional = findById(id);
        if (userOptional.isPresent()) {
            User existingUser = userOptional.get();
            existingUser.setUsername(updatedUser.getUsername());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setRole(updatedUser.getRole());
            return existingUser;
        }
        return null;
    }

    public User deleteById(Long id) {
        Optional<User> userOptional = findById(id);
        if (userOptional.isPresent()) {
            User userToDelete = userOptional.get();
            users.remove(userToDelete);
            return userToDelete;
        }
        return null;
    }
}
