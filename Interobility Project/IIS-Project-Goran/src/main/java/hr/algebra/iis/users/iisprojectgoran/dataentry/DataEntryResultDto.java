package hr.algebra.iis.users.iisprojectgoran.dataentry;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DataEntryResultDto {
    private boolean success;
    private List<String> errors;
    private User savedUser;

    public static DataEntryResultDto failure(List<String> errors) {
        return new DataEntryResultDto(false, errors, null);
    }

    public static DataEntryResultDto success(User savedUser) {
        return new DataEntryResultDto(true, List.of(), savedUser);
    }
}
