package hr.algebra.iis.users.iisprojectgoran.service.interfaces;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserDto> getAllUsers();
    Optional<UserDto> getUserById(Integer id);
    Optional<UserDto> findByName(String name);
    UserDto saveNewUser(UserDto userDto);
    void deleteUser(Integer id);
    void deleteByName(String name);
    void updateUser(UserDto userDto, Integer id);
    void update(String name, UserDto userDto);
}
