package hr.algebra.iis.users.iisprojectgoran.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(name = "UserPort", targetNamespace = "http://soap.isi.algebra.hr/")
public interface UserSoapEndpoint {

    @WebMethod
    @WebResult(name = "user")
    List<UserSoap> getAllUsers();

    @WebMethod
    @WebResult(name = "user")
    UserSoap getUserById(@WebParam(name = "id") Integer id);

    @WebMethod
    @WebResult(name = "user")
    UserSoap saveNewUser(@WebParam(name = "user") UserSoap user);

    @WebMethod
    void deleteUser(@WebParam(name = "id") Integer id);

    @WebMethod
    void updateUser(@WebParam(name = "id") Integer id, @WebParam(name = "user") UserSoap user);

    @WebMethod
    @WebResult(name = "user")
    List<UserSoap> searchUsers(@WebParam(name = "term") String term);

    @WebMethod(operationName = "searchUsersWithApiMode")
    @WebResult(name = "user")
    List<UserSoap> searchUsers(
            @WebParam(name = "term") String term,
            @WebParam(name = "apiMode") String apiMode);
}
