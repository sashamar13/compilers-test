package serialize;

import lombok.*;


import java.util.Objects;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PersonTest {
    String name;
    int age;


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PersonTest that = (PersonTest) o;
        return age == that.age && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}

