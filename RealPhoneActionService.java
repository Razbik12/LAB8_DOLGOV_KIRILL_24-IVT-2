package phone;

import java.math.BigDecimal;
import java.util.Random;

public class RealPhoneActionService implements PhoneActionService {

    private final Random random = new Random();

    @Override
    public void call(Phone phone, String targetPhoneNumber) {
        phone.call(targetPhoneNumber);
    }

    @Override
    public void receiveIncomingCall(Phone phone) {
        if (isIncomingCallGenerated(phone)) {
            phone.receiveIncomingCall();
            return;
        }
        System.out.println("Входящий звонок не поступил. Вероятность звонка: "
                + phone.getIncomingCallProbability());
    }

    @Override
    public void answer(Phone phone) {
        phone.answer();
    }

    @Override
    public void endCall(Phone phone) {
        phone.endCall();
    }

    @Override
    public void topUpBalance(Phone phone, BigDecimal amount) {
        phone.topUpBalance(amount);
    }

    private boolean isIncomingCallGenerated(Phone phone) {
        return random.nextDouble() <= phone.getIncomingCallProbability();
    }
}
