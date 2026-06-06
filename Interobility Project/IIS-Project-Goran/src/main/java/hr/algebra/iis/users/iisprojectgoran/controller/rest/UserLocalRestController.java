package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/local")
@RequiredArgsConstructor
public class UserLocalRestController implements UserBasicRestController {

    private final UserService userService;

    @Override
    @GetMapping("/users")
    public List<UserDto> getAllUsers() throws IOException {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserDto getUserById(@PathVariable Integer id) {
        return userService.getUserById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto saveUser(@RequestBody UserDto user) {
        return userService.saveNewUser(user);
    }

    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
    }

    @PutMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateUser(@PathVariable Integer id, @RequestBody UserDto user) {
        userService.updateUser(user, id);
    }
}
