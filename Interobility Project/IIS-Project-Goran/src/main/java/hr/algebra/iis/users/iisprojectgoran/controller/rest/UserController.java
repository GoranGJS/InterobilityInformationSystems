package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_XML_VALUE;

@RestController
@RequestMapping("/api")
public class UserController {

    @PostMapping(path = "/users-xml", produces = APPLICATION_XML_VALUE, consumes = APPLICATION_XML_VALUE)

    public ResponseEntity<User> postXmlForUser(@RequestBody User user){

        return ResponseEntity.ok(user);

    }
}
