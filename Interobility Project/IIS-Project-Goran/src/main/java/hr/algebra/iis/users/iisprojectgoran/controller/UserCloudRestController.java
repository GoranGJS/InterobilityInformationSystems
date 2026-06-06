package hr.algebra.iis.users.iisprojectgoran.controller;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.model.User;
import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.DefaultAsyncHttpClient;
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
public class UserCloudRestController implements UserBasicRestController{

    @PostMapping(path = "/users-xml", produces = APPLICATION_XML_VALUE, consumes = APPLICATION_XML_VALUE)

    public ResponseEntity<User> postXmlForUser(@RequestBody User user){

        return ResponseEntity.ok(user);

    }

    @Override
    @GetMapping("/users")
    public List<UserDto> getAllUsers() throws IOException {
        AsyncHttpClient client = new DefaultAsyncHttpClient();
        client.prepare("GET", "https://gorest.co.in/public/v2/users")
                .setHeader("Content-Type", "application/json")
                .execute()
                .toCompletableFuture()
                .thenAccept(System.out::println)
                .join();

        try {
            client.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        //extract user name from response

        return List.of();
    }
}
