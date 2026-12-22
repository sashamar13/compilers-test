package serialize;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ChangePassword {
    private String current_password;
    private String new_password;
    private String new_password_confirmation;

}
