package hr.algebra.iis.users.iisprojectgoran.soap;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SoapSearchResultDto {
    private boolean valid;
    private List<String> validationErrors;
    private List<UserDto> users;
    private String generatedXml;

    public static SoapSearchResultDto invalid(List<String> validationErrors, String generatedXml) {
        return new SoapSearchResultDto(false, validationErrors, List.of(), generatedXml);
    }

    public static SoapSearchResultDto success(List<UserDto> users, String generatedXml) {
        return new SoapSearchResultDto(true, List.of(), users, generatedXml);
    }
}
