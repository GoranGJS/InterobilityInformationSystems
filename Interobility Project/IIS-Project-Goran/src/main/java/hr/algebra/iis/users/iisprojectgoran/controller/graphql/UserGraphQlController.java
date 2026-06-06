package hr.algebra.iis.users.iisprojectgoran.controller.graphql;

import hr.algebra.iis.users.iisprojectgoran.configuration.ApiModeProperties;
import hr.algebra.iis.users.iisprojectgoran.dto.GraphUser;
import hr.algebra.iis.users.iisprojectgoran.dto.UserInput;
import hr.algebra.iis.users.iisprojectgoran.model.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.service.UserGraphQlService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class UserGraphQlController {

    private final UserGraphQlService userGraphQlService;
    private final ApiModeProperties apiModeProperties;

    @QueryMapping
    public List<GraphUser> users(@Argument ApiMode apiMode) throws IOException {
        ApiMode mode = apiMode != null ? apiMode : apiModeProperties.getMode();
        return userGraphQlService.getUsers(mode);
    }

    @QueryMapping
    public GraphUser user(@Argument Integer id) {
        return userGraphQlService.getUserById(id).orElse(null);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public GraphUser createUser(@Argument UserInput input) {
        return userGraphQlService.createUser(input);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public GraphUser updateUser(@Argument Integer id, @Argument UserInput input) {
        return userGraphQlService.updateUser(id, input);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public boolean deleteUser(@Argument Integer id) {
        return userGraphQlService.deleteUser(id);
    }
}
