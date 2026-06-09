package hr.algebra.iis.users.iisprojectgoran.controller.graphql;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import hr.algebra.iis.users.iisprojectgoran.service.GraphQlUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class UserGraphQlController {
    

    private final GraphQlUserService userGraphQlService;

    @QueryMapping
    public List<User> users() {
        return userGraphQlService.getLocalUsers();
    }

    @QueryMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User user(@Argument Integer id) {
        return userGraphQlService.getUserById(id).orElse(null);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User createUser(@Argument User input) {
        return userGraphQlService.createUser(input);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User updateUser(@Argument Integer id, @Argument User input) {
        return userGraphQlService.updateUser(id, input);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public boolean deleteUser(@Argument Integer id) {
        return userGraphQlService.deleteUser(id);
    }
}
