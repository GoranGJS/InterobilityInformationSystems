package hr.algebra.iis.users.iisprojectgoran.service.interfaces;

import hr.algebra.iis.users.iisprojectgoran.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Integer id);
    User saveNewUser(User user);
    void deleteUser(Integer id);
    void deleteByName(String name);
    void updateUser(User user, Integer id);
    void update(String name, User user);
}
