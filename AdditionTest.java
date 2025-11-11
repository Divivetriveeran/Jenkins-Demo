import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdditionTest {
    @Test
    public void testAddPositive() {
        assertEquals(5, Addition.add(2, 3));
    }

    @Test
    public void testAddWithNegative() {
        assertEquals(0, Addition.add(-1, 1));
    }

    @Test
    public void testAddZero() {
        assertEquals(0, Addition.add(0, 0));
    }
}
//Testcases for Addition class using JUnit framework