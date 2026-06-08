package hr.algebra.iis.users.iisprojectgoran.service.impl;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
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
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertDomainToDto)
                .toList();
    }

    @Override
    public Optional<UserDto> getUserById(Integer id) {
        return userRepository.findById(id).map(this::convertDomainToDto);
    }

    @Override
    public Optional<UserDto> findByName(String name) {
        return userRepository.findByName(name).map(this::convertDomainToDto);
    }

    @Override
    public UserDto saveNewUser(UserDto userDto) {
        return convertDomainToDto(userRepository.save(convertDtoToDomain(userDto)));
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
    public void updateUser(UserDto userDto, Integer id) {
        User user = userRepository.findById(id).orElseThrow();

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setGender(userDto.getGender());
        user.setStatus(userDto.getStatus());

        userRepository.save(user);
    }

    @Override
    public void update(String name, UserDto userDto) {
        User user = userRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + name));

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setGender(userDto.getGender());
        user.setStatus(userDto.getStatus());

        userRepository.save(user);
    }

    private UserDto convertDomainToDto(User user) {
        return new UserDto(
                user.getName(),
                user.getEmail(),
                user.getGender(),
                user.getStatus());
    }

    private User convertDtoToDomain(UserDto userDto) {
        return new User(
                userDto.getName(),
                userDto.getEmail(),
                userDto.getGender(),
                userDto.getStatus());
    }
}
