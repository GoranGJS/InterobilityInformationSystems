package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.model.User;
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

    private final SoapSearchService soapSearchService;

    @Override
    public List<User> searchUsers(String term) {
        try {
            return soapSearchService.search(term);
        } catch (IllegalArgumentException exception) {
            throw new WebServiceException(exception.getMessage(), exception);
        } catch (Exception exception) {
            throw new WebServiceException("SOAP search failed: " + exception.getMessage(), exception);
        }
    }
}
