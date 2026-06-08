package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.dto.GraphUser;
import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.dto.UserInput;
import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.repository.UserRepository;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserGraphQlService {

    private final CloudUserService cloudUserService;
    private final UserService userService;
    private final UserRepository userRepository;

    public List<GraphUser> getLocalUsers() {
        return userRepository.findAll().stream()
                .map(this::fromLocalUser)
                .toList();
    }

    public List<GraphUser> getUsers(ApiMode apiMode) throws IOException {
        if (apiMode == ApiMode.ONLINE) {
            return cloudUserService.getAllUsers().stream()
                    .map(this::fromCloudUser)
                    .toList();
        }
        return getLocalUsers();
    }

    public Optional<GraphUser> getUserById(Integer id) {
        return userRepository.findById(id).map(this::fromLocalUser);
    }

    public GraphUser createUser(UserInput input) {
        User saved = userRepository.save(new User(
                input.getName(),
                input.getEmail(),
                input.getGender(),
                input.getStatus()));
        return fromLocalUser(saved);
    }

    public GraphUser updateUser(Integer id, UserInput input) {
        userService.updateUser(input.toUserDto(), id);
        return userRepository.findById(id)
                .map(this::fromLocalUser)
                .orElseThrow();
    }

    public boolean deleteUser(Integer id) {
        if (userRepository.existsById(id)) {
            userService.deleteUser(id);
            return true;
        }
        return false;
    }

    private GraphUser fromCloudUser(UserDto user) {
        return new GraphUser(null, user.getName(), user.getEmail(), user.getGender(), user.getStatus());
    }

    private GraphUser fromLocalUser(User user) {
        return new GraphUser(user.getId(), user.getName(), user.getEmail(), user.getGender(), user.getStatus());
    }
}
