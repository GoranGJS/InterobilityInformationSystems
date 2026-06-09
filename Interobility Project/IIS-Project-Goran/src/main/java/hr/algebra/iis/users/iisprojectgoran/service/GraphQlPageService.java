package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.dto.GraphQlPageResultDto;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.ExecutionGraphQlService;
import org.springframework.graphql.support.DefaultExecutionGraphQlRequest;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GraphQlPageService {

    private final ExecutionGraphQlService executionGraphQlService;

    private final ObjectMapper objectMapper = JsonMapper.builder()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .build();

    public GraphQlPageResultDto execute(String query) {
        String trimmedQuery = query == null ? "" : query.trim();
        if (trimmedQuery.isBlank()) {
            return new GraphQlPageResultDto(trimmedQuery, "", List.of("Query is empty."));
        }

        try {
            var request = new DefaultExecutionGraphQlRequest(
                    trimmedQuery, null, null, null,
                    UUID.randomUUID().toString(), null);

            //calls UserGraphQlController
            var response = executionGraphQlService.execute(request).block();

            if (response == null) {
                return new GraphQlPageResultDto(trimmedQuery, "", List.of("No response from GraphQL engine."));
            }

            List<String> errors = new ArrayList<>();
            response.getErrors().forEach(error -> errors.add(error.getMessage()));

            Object data = response.getData();
            String resultJson = data == null ? "null" : objectMapper.writeValueAsString(data);

            return new GraphQlPageResultDto(trimmedQuery, resultJson, errors);
        } catch (Exception exception) {
            return new GraphQlPageResultDto(trimmedQuery, "", List.of(exception.getMessage()));
        }
    }

    public List<String[]> exampleQueries() {
        return List.of(
                new String[]{"All users", """
                        query {
                          users {
                            id
                            name
                            email
                            gender
                            status
                          }
                        }"""},
                new String[]{"User by id (admin)", """
                        query {
                          user(id: 1) {
                            id
                            name
                            email
                            gender
                            status
                          }
                        }"""},
                new String[]{"Create user (admin)", """
                        mutation {
                          createUser(input: {
                            name: "New User"
                            email: "new@example.com"
                            gender: "male"
                            status: "active"
                          }) {
                            id
                            name
                            email
                          }
                        }"""},
                new String[]{"Update user (admin)", """
                        mutation {
                          updateUser(id: 1, input: {
                            name: "Updated User"
                            email: "updated@example.com"
                            gender: "female"
                            status: "inactive"
                          }) {
                            id
                            name
                            email
                            status
                          }
                        }"""},
                new String[]{"Delete user (admin)", """
                        mutation {
                          deleteUser(id: 1)
                        }"""}
        );
    }

    public String defaultQuery() {
        return """
                query {
                  users {
                    id
                    name
                    email
                    gender
                    status
                  }
                }""";
    }
}
