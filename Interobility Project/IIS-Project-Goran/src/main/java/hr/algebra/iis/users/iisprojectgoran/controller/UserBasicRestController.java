package hr.algebra.iis.users.iisprojectgoran.controller;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;

import java.io.IOException;
import java.util.List;

public interface UserBasicRestController {
    List<UserDto> getAllUsers() throws IOException;

}
