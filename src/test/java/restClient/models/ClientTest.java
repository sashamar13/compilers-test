package restClient.models;

import lombok.*;
import serialize.Address;

@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClientTest {
    private String first_name;
    private String last_name;
    private String phone;
    private String dob;
    private String password;
    private String email;
    private Address address;

}
