import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.services.netologyhw5.services.WorkRestService;

public class WorkRestServiceTest {

    @Test
    public void test() {
        WorkRestService service = new WorkRestService();

        int income = 55_000;
        int expenses = 20_000;
        int threshold = 70_000;

        int actual = service.calculate(55_000, 20_000, 70_000);

        int expected = 4;

        Assertions.assertEquals( expected, actual);
    }
}
