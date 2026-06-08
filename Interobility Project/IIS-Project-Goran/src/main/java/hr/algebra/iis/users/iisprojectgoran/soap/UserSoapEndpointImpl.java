package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.repository.UserRepository;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceException;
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
            if (!result.isValid()) {
                return List.of();
            }
            return result.getUsers().stream()
                    .map(this::toSoapFromDto)
                    .toList();
        } catch (Exception exception) {
            return List.of();
        }
    }

    @Override
    public List<UserSoap> searchUsers(String term, String apiMode) {
        try {
            ApiMode mode = ApiMode.ONLINE.name().equalsIgnoreCase(apiMode) ? ApiMode.ONLINE : ApiMode.OFFLINE;
            SoapSearchResultDto result = soapSearchService.search(term, mode);
            if (!result.isValid()) {
                throw new WebServiceException(String.join("; ", result.getValidationErrors()));
            }
            return result.getUsers().stream()
                    .map(this::toSoapFromDto)
                    .toList();
        } catch (WebServiceException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new WebServiceException("SOAP search failed: " + exception.getMessage(), exception);
        }
    }

    private UserSoap toSoapFromDto(UserDto dto) {
        return new UserSoap(null, dto.getName(), dto.getEmail(), dto.getGender(), dto.getStatus());
    }

    private UserSoap toSoap(UserDto dto) {
        List<UserDto> userDtoList = userService.getAllUsers().stream()
                .filter(u -> u.getName().equals(dto.getName()))
                .toList();

        User user = repository.findByName(userDtoList.getFirst().getName()).get();

        return new UserSoap(
                user.getId(),
                dto.getName(),
                dto.getEmail(),
                dto.getGender(),
                dto.getStatus());
    }

    private UserDto toDto(UserSoap userSoap) {
        return new UserDto(
                userSoap.getName(),
                userSoap.getEmail(),
                userSoap.getGender(),
                userSoap.getStatus());
    }
}
