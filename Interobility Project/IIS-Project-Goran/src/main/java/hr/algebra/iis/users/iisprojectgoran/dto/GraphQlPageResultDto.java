package hr.algebra.iis.users.iisprojectgoran.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GraphQlPageResultDto {
    private String query;
    private String resultJson;
    private List<String> errors;

    public boolean hasErrors() {
        return errors != null && !errors.isEmpty();
    }
}
