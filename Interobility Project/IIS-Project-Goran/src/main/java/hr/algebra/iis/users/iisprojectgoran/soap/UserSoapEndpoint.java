package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "UserPort", targetNamespace = "http://soap.isi.algebra.hr/")
public interface UserSoapEndpoint {
    @WebMethod
    @WebResult(name = "user")
    List<User> searchUsers(@WebParam(name = "term") String term);
}
