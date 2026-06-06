package hr.algebra.iis.users.iisprojectgoran.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor          // JAXB needs a default constructor
@AllArgsConstructor         // convenience for our mapper
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "user", propOrder = {
        "id", "name", "email", "gender", "status"
})
public class UserSoap {
    private Integer id;
    private String name;
    private String email;
    private String gender;
    private String status;
}
