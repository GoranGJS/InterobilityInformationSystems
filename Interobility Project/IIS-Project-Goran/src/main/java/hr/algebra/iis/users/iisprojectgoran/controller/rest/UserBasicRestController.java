package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import hr.algebra.iis.users.iisprojectgoran.model.User;

import java.io.IOException;
import java.util.List;

public interface UserBasicRestController {
    List<User> getAllUsers() throws IOException;

}
