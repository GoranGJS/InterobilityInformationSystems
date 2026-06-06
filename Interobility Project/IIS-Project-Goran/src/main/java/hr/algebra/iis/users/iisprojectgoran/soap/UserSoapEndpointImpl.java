package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.dto.SoapSearchResultDto;
import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.repository.UserRepository;
import hr.algebra.iis.users.iisprojectgoran.service.SoapSearchService;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import jakarta.jws.WebService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@WebService(
        serviceName = "UserService",
        portName = "UserPort",
        endpointInterface = "hr.algebra.iis.users.iisprojectgoran.soap.UserSoapEndpoint",
        targetNamespace = "http://soap.isi.algebra.hr/")
public class UserSoapEndpointImpl implements UserSoapEndpoint {

    private final UserService userService;
    private final UserRepository repository;
    private final SoapSearchService soapSearchService;

    @Override
    public List<UserSoap> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(this::toSoap)
                .toList();
    }

    @Override
    public UserSoap getUserById(Integer id) {
        // Optional -> object or null (SOAP returns an absent element)
        return userService.getUserById(id)
                .map(this::toSoap)
                .orElse(null);
    }

    @Override
    public UserSoap saveNewUser(UserSoap user) {
        return toSoap(userService.saveNewUser(toDto(user)));
    }

    @Override
    public void deleteUser(Integer id) {
        userService.deleteUser(id);
    }

    @Override
    public void updateUser(Integer id, UserSoap user) {
        userService.updateUser(toDto(user), id);
    }

    @Override
    public List<UserSoap> searchUsers(String term) {
        try {
            SoapSearchResultDto result = soapSearchService.search(term, ApiMode.ONLINE);
            if (!result.valid()) {
                return List.of();
            }
            return result.users().stream()
                    .map(this::toSoapFromDto)
                    .toList();
        } catch (Exception exception) {
            return List.of();
        }
    }

   // ---- mapping helpers ----
    private UserSoap toSoapFromDto(UserDto dto) {
        return new UserSoap(null, dto.name(), dto.email(), dto.gender(), dto.status());
    }

    private UserSoap toSoap(UserDto dto) {

        List<UserDto> userDtoList = userService.getAllUsers().stream()
                .filter(u -> u.name().equals(dto.name()))
                .toList();

        User user = repository.findByName(userDtoList.getFirst().name()).get();

        return new UserSoap(
                user.getId(),
                dto.name(),
                dto.email(),
                dto.gender(),
                dto.status());
    }

    private UserDto toDto(UserSoap userSoap) {
        return new UserDto(
                userSoap.getName(),
                userSoap.getEmail(),
                userSoap.getGender(),
                userSoap.getStatus());
    }
}
