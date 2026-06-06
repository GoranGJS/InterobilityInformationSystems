package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.service.CloudUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_XML_VALUE;

@RestController
@RequestMapping("/api/cloud")
@RequiredArgsConstructor
public class UserCloudRestController implements UserBasicRestController {

    private final CloudUserService cloudUserService;

    @PostMapping(path = "/users-xml", produces = APPLICATION_XML_VALUE, consumes = APPLICATION_XML_VALUE)
    public ResponseEntity<User> postXmlForUser(@RequestBody User user) {
        return ResponseEntity.ok(user);
    }

    @Override
    @GetMapping("/users")
    public List<UserDto> getAllUsers() throws IOException {
        return cloudUserService.getAllUsers();
    }
}
