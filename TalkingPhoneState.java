package phone;

import java.math.BigDecimal;

public class TalkingPhoneState implements PhoneState {

    @Override
    public PhoneStateName getStateName() {
        return PhoneStateName.TALKING;
    }

    @Override
    public void call(Phone phone, String targetPhoneNumber) {
        System.out.println("Позвонить нельзя: телефон уже находится в разговоре");
    }

    @Override
    public void receiveIncomingCall(Phone phone) {
        System.out.println("Входящий звонок пропущен: телефон занят");
    }

    @Override
    public void answer(Phone phone) {
        System.out.println("Ответить нельзя: разговор уже идет");
    }

    @Override
    public void endCall(Phone phone) {
        System.out.println("Разговор завершен");
        phone.changeState(new WaitingPhoneState());
    }

    @Override
    public void topUpBalance(Phone phone, BigDecimal amount) {
        phone.addBalance(amount);
        System.out.println("Баланс пополнен во время разговора. Текущий баланс: " + phone.getFormattedBalance());
    }
}
