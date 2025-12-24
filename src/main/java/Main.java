import ru.netology.services.netologyhw5.services.WorkRestService;

public class Main {
    public static void main(String[] args) {
        WorkRestService service = new WorkRestService();

        int income = 55_000;
        int expenses = 20_000;
        int threshold = 70_000;

        int vacationMonths = service.calculate(55_000, 20_000, 70_000);
        System.out.println("Количество месяцев отдыха в году: " + vacationMonths);


    }
}
