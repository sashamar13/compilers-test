package serialize;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LoginTestResponce {
    private String access_token;
    private String token_type;
    private int expires_in;

}
