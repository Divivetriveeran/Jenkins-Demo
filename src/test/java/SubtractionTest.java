import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SubtractionTest {
    @Test
    public void testSubPositive() {
        assertEquals(2, Subtraction.sub(5, 3));
    }

    @Test
    public void testSubNegatives() {
        assertEquals(0, Subtraction.sub(-1, -1));
    }

    @Test
    public void testSubToNegative() {
        assertEquals(-5, Subtraction.sub(0, 5));
    }
}
