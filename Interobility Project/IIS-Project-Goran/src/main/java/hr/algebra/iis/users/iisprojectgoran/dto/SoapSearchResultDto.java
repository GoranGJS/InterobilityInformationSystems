package hr.algebra.iis.users.iisprojectgoran.dto;

import java.util.List;

public record SoapSearchResultDto(
        boolean valid,
        List<String> validationErrors,
        List<UserDto> users,
        String generatedXml
) {
    public static SoapSearchResultDto invalid(List<String> validationErrors, String generatedXml) {
        return new SoapSearchResultDto(false, validationErrors, List.of(), generatedXml);
    }

    public static SoapSearchResultDto success(List<UserDto> users, String generatedXml) {
        return new SoapSearchResultDto(true, List.of(), users, generatedXml);
    }
}
