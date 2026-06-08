package hr.algebra.iis.users.iisprojectgoran.dto;

import java.util.List;

public record GraphQlPageResultDto(
        String query,
        String resultJson,
        List<String> errors
) {
    public boolean hasErrors() {
        return errors != null && !errors.isEmpty();
    }
}
