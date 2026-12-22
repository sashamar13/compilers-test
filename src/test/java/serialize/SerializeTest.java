package serialize;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

public class SerializeTest {
@Test
    public void Test () {
    ObjectMapper objectMapper = new ObjectMapper();
    PersonTest personTest = new PersonTest("Petya", 20);
    String json = objectMapper.writeValueAsString(personTest);
    System.out.println(json);
    PersonTest personTestDeserialize = objectMapper.readValue(json, PersonTest.class);
    System.out.println(personTestDeserialize);
}
}
