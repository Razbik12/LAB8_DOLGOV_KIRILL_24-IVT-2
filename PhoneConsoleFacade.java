package phone;

import java.math.BigDecimal;
import java.util.List;

public class PhoneConsoleFacade {

    private static final String STUDENT_PHONE_NUMBER = "+7-900-111-22-33";
    private static final String BUSINESS_PHONE_NUMBER = "+7-900-444-55-66";
    private static final String TARGET_PHONE_NUMBER = "+7-900-777-88-99";
    private static final BigDecimal TOP_UP_AMOUNT = new BigDecimal("30.00");
    private static final String SEPARATOR = "--------------------------------------------------";

    private final PhoneFactory studentPhoneFactory = new StudentPhoneFactory();
    private final PhoneFactory businessPhoneFactory = new BusinessPhoneFactory();
    private final PhoneActionService phoneActionService;

    public PhoneConsoleFacade() {
        PhoneActionService realPhoneActionService = new RealPhoneActionService();
        phoneActionService = new PhoneActionServiceProxy(realPhoneActionService);
    }

    public void runDemo() {
        printHeader();

        Phone studentPhone = studentPhoneFactory.createPhone(STUDENT_PHONE_NUMBER);
        Phone businessPhone = businessPhoneFactory.createPhone(BUSINESS_PHONE_NUMBER);

        printPhoneInfo("Создан студенческий телефон", studentPhone);
        printPhoneInfo("Создан рабочий телефон", businessPhone);

        List<PhoneCommand> phoneCommandList = List.of(
                new CallPhoneCommand(phoneActionService, studentPhone, TARGET_PHONE_NUMBER),
                new CallPhoneCommand(phoneActionService, studentPhone, TARGET_PHONE_NUMBER),
                new TopUpBalanceCommand(phoneActionService, studentPhone, TOP_UP_AMOUNT),
                new ReceiveIncomingCallCommand(phoneActionService, studentPhone),
                new AnswerPhoneCommand(phoneActionService, studentPhone),
                new EndCallPhoneCommand(phoneActionService, studentPhone),
                new ReceiveIncomingCallCommand(phoneActionService, businessPhone),
                new EndCallPhoneCommand(phoneActionService, businessPhone)
        );

        for (PhoneCommand phoneCommand : phoneCommandList) {
            executeCommand(phoneCommand);
        }

        printPhoneInfo("Итоговое состояние студенческого телефона", studentPhone);
        printPhoneInfo("Итоговое состояние рабочего телефона", businessPhone);
    }

    private void executeCommand(PhoneCommand phoneCommand) {
        System.out.println();
        System.out.println(SEPARATOR);
        System.out.println("Команда: " + phoneCommand.getName());
        phoneCommand.execute();
    }

    private void printHeader() {
        System.out.println("ЛР1 ДОЛГОВ КИРИЛЛ ВИКТОРОИЧ 24-ИВТ-2. Вариант 8. Модель телефона с паттернами");
        System.out.println(SEPARATOR);
        System.out.println("Паттерны: Builder, Factory Method, Facade, Proxy, State, Command");
    }

    private void printPhoneInfo(String title, Phone phone) {
        System.out.println();
        System.out.println(title);
        System.out.println("Номер: " + phone.getPhoneNumber());
        System.out.println("Баланс: " + phone.getFormattedBalance());
        System.out.println("Вероятность входящего звонка: " + phone.getIncomingCallProbability());
        System.out.println("Состояние: " + phone.getFormattedStateName());
    }
}
