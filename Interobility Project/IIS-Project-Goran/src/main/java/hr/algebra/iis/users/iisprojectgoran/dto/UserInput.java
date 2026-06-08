package hr.algebra.iis.users.iisprojectgoran.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserInput {
    private String name;
    private String email;
    private String gender;
    private String status;

    public UserDto toUserDto() {
        return new UserDto(name, email, gender, status);
    }
}
