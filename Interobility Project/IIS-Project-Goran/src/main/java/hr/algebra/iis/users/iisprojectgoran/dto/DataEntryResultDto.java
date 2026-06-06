package hr.algebra.iis.users.iisprojectgoran.dto;

import java.util.List;

public record DataEntryResultDto(
        boolean success,
        List<String> errors,
        UserDto savedUser
) {
    public static DataEntryResultDto failure(List<String> errors) {
        return new DataEntryResultDto(false, errors, null);
    }

    public static DataEntryResultDto success(UserDto savedUser) {
        return new DataEntryResultDto(true, List.of(), savedUser);
    }
}
