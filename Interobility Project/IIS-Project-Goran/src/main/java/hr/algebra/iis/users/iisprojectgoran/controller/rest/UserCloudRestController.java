package hr.algebra.iis.users.iisprojectgoran.controller.rest;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.service.CloudUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/cloud")
@RequiredArgsConstructor
public class UserCloudRestController implements UserBasicRestController {

    private final CloudUserService cloudUserService;

    @Override
    @GetMapping("/users")
    public List<User> getAllUsers() throws IOException {
        return cloudUserService.getAllUsers();
    }
}
