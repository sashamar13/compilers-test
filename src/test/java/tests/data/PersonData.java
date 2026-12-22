package tests.data;

import java.util.stream.Stream;

public class PersonData {
    public static Stream <String> getNames() {
        return Stream.of("Петя","Сережа", "Саша", "Витя", "Миша");
    }
}
