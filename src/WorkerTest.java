import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WorkerTest {

    @Test
    void testWeeklyPay() {
        Worker w = new Worker("a","b","1","Mr",2000, 20);
        Assertions.assertEquals(800.0, w.calculateWeeklyPay(40));
        Assertions.assertEquals(1100.0, w.calculateWeeklyPay(50));
    }
}
