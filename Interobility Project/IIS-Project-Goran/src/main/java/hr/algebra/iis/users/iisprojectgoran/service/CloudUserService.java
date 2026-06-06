package hr.algebra.iis.users.iisprojectgoran.service;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;
import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import lombok.AllArgsConstructor;
import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.DefaultAsyncHttpClient;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@AllArgsConstructor
public class CloudUserService {

    private static final String GOREST_USERS_URL = "https://gorest.co.in/public/v2/users";

    private final JsonMapper jsonMapper;

    public List<UserDto> getAllUsers() throws IOException {
        try (AsyncHttpClient client = new DefaultAsyncHttpClient()) {
            String responseBody = client.prepareGet(GOREST_USERS_URL)
                    .setHeader("Content-Type", "application/json")
                    .execute()
                    .toCompletableFuture()
                    .join()
                    .getResponseBody();

            return jsonMapper.readValue(responseBody, new TypeReference<>() {});
        }
    }
}
