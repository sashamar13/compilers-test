package serialize;

import lombok.*;

import java.util.Objects;
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UpdateUserTest {
    private String first_name;
    private String last_name;
    private String phone;
    private String dob;
    private String password;
    private String email;
    private Address address;
}
