package serialize;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private String street;
    private String house_number;
    private String city;
    private String state;
    private String country;
    private String postal_code;
}

