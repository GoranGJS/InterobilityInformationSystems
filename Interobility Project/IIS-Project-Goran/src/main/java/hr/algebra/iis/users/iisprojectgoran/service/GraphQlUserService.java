package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.repository.UserRepository;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GraphQlUserService {

    private final UserService userService;
    private final UserRepository userRepository;

    public List<User> getLocalUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    public User createUser(User input) {
        return userService.saveNewUser(input);
    }

    public User updateUser(Integer id, User input) {
        userService.updateUser(input, id);
        return userRepository.findById(id).orElseThrow();
    }

    public boolean deleteUser(Integer id) {
        if (userRepository.existsById(id)) {
            userService.deleteUser(id);
            return true;
        }
        return false;
    }
}
