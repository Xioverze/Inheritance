import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SalaryWorkerTest {

    @Test
    void testSalaryWeekly() {
        SalaryWorker s =
                new SalaryWorker("a","b","2","Ms",2000, 0, 52000);
        assertEquals(1000.0, s.calculateWeeklyPay(999));
    }
}
