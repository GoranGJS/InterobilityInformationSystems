package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.repository.UserRepository;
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
    public UserDto saveNewUser(UserDto userDto) {
        return convertDomainToDto(userRepository.save(convertDtoToDomain(userDto)));
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public void updateUser(UserDto userDto, Integer id) {
        User user = userRepository.findById(id).orElseThrow();

        user.setName(userDto.name());
        user.setEmail(userDto.email());
        user.setGender(userDto.gender());
        user.setStatus(userDto.status());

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
                userDto.name(),
                userDto.email(),
                userDto.gender(),
                userDto.status());
    }
}
