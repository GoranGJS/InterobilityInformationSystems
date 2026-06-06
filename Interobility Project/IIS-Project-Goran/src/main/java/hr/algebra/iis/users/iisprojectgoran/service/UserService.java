package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserDto> getAllUsers();
    Optional<UserDto> getUserById(Integer id);
    UserDto saveNewUser(UserDto userDto);
    void deleteUser(Integer id);
    void updateUser(UserDto userDto, Integer id);
}
