package phone;

import java.math.BigDecimal;

public class PhoneActionServiceProxy implements PhoneActionService {

    private static final String OUTGOING_CALL_ACTION_NAME = "исходящий звонок";
    private static final String INCOMING_CALL_ACTION_NAME = "входящий звонок";
    private static final String ANSWER_ACTION_NAME = "ответ на звонок";
    private static final String END_CALL_ACTION_NAME = "завершение разговора";

    private final PhoneActionService phoneActionService;

    public PhoneActionServiceProxy(PhoneActionService phoneActionService) {
        this.phoneActionService = phoneActionService;
    }

    @Override
    public void call(Phone phone, String targetPhoneNumber) {
        if (isActionDenied(phone, OUTGOING_CALL_ACTION_NAME)) {
            return;
        }
        phoneActionService.call(phone, targetPhoneNumber);
    }

    @Override
    public void receiveIncomingCall(Phone phone) {
        if (isActionDenied(phone, INCOMING_CALL_ACTION_NAME)) {
            return;
        }
        phoneActionService.receiveIncomingCall(phone);
    }

    @Override
    public void answer(Phone phone) {
        if (isActionDenied(phone, ANSWER_ACTION_NAME)) {
            return;
        }
        phoneActionService.answer(phone);
    }

    @Override
    public void endCall(Phone phone) {
        if (isActionDenied(phone, END_CALL_ACTION_NAME)) {
            return;
        }
        phoneActionService.endCall(phone);
    }

    @Override
    public void topUpBalance(Phone phone, BigDecimal amount) {
        phoneActionService.topUpBalance(phone, amount);
    }

    private boolean isActionDenied(Phone phone, String actionName) {
        if (!phone.hasNegativeBalance() && !phone.isBlocked()) {
            return false;
        }
        System.out.println("Proxy: действие запрещено — " + actionName + ". Телефон заблокирован.");
        return true;
    }
}
