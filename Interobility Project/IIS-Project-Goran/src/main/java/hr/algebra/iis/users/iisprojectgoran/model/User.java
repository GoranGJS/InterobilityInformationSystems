package hr.algebra.iis.users.iisprojectgoran.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@JacksonXmlRootElement
public class User {
    @JacksonXmlProperty
    private Integer id;
    @JacksonXmlProperty
    private String name;
    @JacksonXmlProperty
    private String email;
    @JacksonXmlProperty
    private String gender;
    @JacksonXmlProperty
    private String status;
}
