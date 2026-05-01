package phone;

import java.math.BigDecimal;

public class TopUpBalanceCommand implements PhoneCommand {

    private static final String COMMAND_NAME = "Пополнить баланс";

    private final PhoneActionService phoneActionService;
    private final Phone phone;
    private final BigDecimal amount;

    public TopUpBalanceCommand(PhoneActionService phoneActionService,
                               Phone phone,
                               BigDecimal amount) {
        this.phoneActionService = phoneActionService;
        this.phone = phone;
        this.amount = amount;
    }

    @Override
    public String getName() {
        return COMMAND_NAME;
    }

    @Override
    public void execute() {
        phoneActionService.topUpBalance(phone, amount);
    }
}
