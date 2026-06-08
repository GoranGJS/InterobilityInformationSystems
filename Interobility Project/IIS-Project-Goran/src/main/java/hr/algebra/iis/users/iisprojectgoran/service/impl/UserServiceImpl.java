package hr.algebra.iis.users.iisprojectgoran.service.impl;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.repository.UserRepository;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public User saveNewUser(User user) {
        user.setId(null);
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public void deleteByName(String name) {
        User user = userRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + name));
        userRepository.delete(user);
    }

    @Override
    public void updateUser(User incoming, Integer id) {
        User user = userRepository.findById(id).orElseThrow();

        user.setName(incoming.getName());
        user.setEmail(incoming.getEmail());
        user.setGender(incoming.getGender());
        user.setStatus(incoming.getStatus());

        userRepository.save(user);
    }

    @Override
    public void update(String name, User incoming) {
        User user = userRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + name));

        user.setName(incoming.getName());
        user.setEmail(incoming.getEmail());
        user.setGender(incoming.getGender());
        user.setStatus(incoming.getStatus());

        userRepository.save(user);
    }
}
