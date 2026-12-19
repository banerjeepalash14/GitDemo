import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculateTests {
    @Test
    public void addTest() {
        Calculator cal = new Calculator();
        int res = cal.add(5, 3);
        Assertions.assertEquals(8, res);
    }
    @Test
        public void subTest()
        {
            Calculator cal = new Calculator();
            int res = cal.sub(5, 3);
            Assertions.assertEquals(2, res);
        }
    }
