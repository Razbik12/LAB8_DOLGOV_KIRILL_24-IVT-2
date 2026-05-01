package phone;

public class AnswerPhoneCommand implements PhoneCommand {

    private static final String COMMAND_NAME = "Ответить на звонок";

    private final PhoneActionService phoneActionService;
    private final Phone phone;

    public AnswerPhoneCommand(PhoneActionService phoneActionService, Phone phone) {
        this.phoneActionService = phoneActionService;
        this.phone = phone;
    }

    @Override
    public String getName() {
        return COMMAND_NAME;
    }

    @Override
    public void execute() {
        phoneActionService.answer(phone);
    }
}
