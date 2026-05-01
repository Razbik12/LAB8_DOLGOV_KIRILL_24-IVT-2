package phone;

public class EndCallPhoneCommand implements PhoneCommand {

    private static final String COMMAND_NAME = "Завершить разговор";

    private final PhoneActionService phoneActionService;
    private final Phone phone;

    public EndCallPhoneCommand(PhoneActionService phoneActionService, Phone phone) {
        this.phoneActionService = phoneActionService;
        this.phone = phone;
    }

    @Override
    public String getName() {
        return COMMAND_NAME;
    }

    @Override
    public void execute() {
        phoneActionService.endCall(phone);
    }
}
