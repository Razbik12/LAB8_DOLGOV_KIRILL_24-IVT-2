package phone;

public class ReceiveIncomingCallCommand implements PhoneCommand {

    private static final String COMMAND_NAME = "Смоделировать входящий звонок";

    private final PhoneActionService phoneActionService;
    private final Phone phone;

    public ReceiveIncomingCallCommand(PhoneActionService phoneActionService, Phone phone) {
        this.phoneActionService = phoneActionService;
        this.phone = phone;
    }

    @Override
    public String getName() {
        return COMMAND_NAME;
    }

    @Override
    public void execute() {
        phoneActionService.receiveIncomingCall(phone);
    }
}
