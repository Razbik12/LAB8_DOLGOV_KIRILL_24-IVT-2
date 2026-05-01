package phone;

public class CallPhoneCommand implements PhoneCommand {

    private static final String COMMAND_NAME = "Позвонить";

    private final PhoneActionService phoneActionService;
    private final Phone phone;
    private final String targetPhoneNumber;

    public CallPhoneCommand(PhoneActionService phoneActionService,
                            Phone phone,
                            String targetPhoneNumber) {
        this.phoneActionService = phoneActionService;
        this.phone = phone;
        this.targetPhoneNumber = targetPhoneNumber;
    }

    @Override
    public String getName() {
        return COMMAND_NAME;
    }

    @Override
    public void execute() {
        phoneActionService.call(phone, targetPhoneNumber);
    }
}
