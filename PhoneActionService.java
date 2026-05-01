package phone;

import java.math.BigDecimal;

public interface PhoneActionService {

    void call(Phone phone, String targetPhoneNumber);

    void receiveIncomingCall(Phone phone);

    void answer(Phone phone);

    void endCall(Phone phone);

    void topUpBalance(Phone phone, BigDecimal amount);
}
