package hr.algebra.iis.users.iisprojectgoran.dto;

public record UserInput(
        String name,
        String email,
        String gender,
        String status
) {
    public UserDto toUserDto() {
        return new UserDto(name, email, gender, status);
    }
}
