import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    Person p;

    @BeforeEach
    void setup() {
        p = new Person("John", "Doe", "12345", "Mr.", 2000);
    }

    @Test
    void testFullName() {
        assertEquals("John Doe", p.fullName());
    }

    @Test
    void testFormalName() {
        assertEquals("Mr. John Doe", p.formalName());
    }

    @Test
    void testAgeByYear() {
        assertEquals(25, p.getAge(2025));
    }

    @Test
    void testToCSV() {
        assertEquals("John,Doe,12345,Mr.,2000", p.toCSV());
    }

    @Test
    void testToJSON() {
        assertTrue(p.toJSON().contains("\"ID\":\"12345\""));
    }

    @Test
    void testToXML() {
        assertTrue(p.toXML().contains("<Person>"));
    }
}
