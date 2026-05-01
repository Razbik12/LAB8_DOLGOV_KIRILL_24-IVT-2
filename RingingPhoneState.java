package phone;

import java.math.BigDecimal;

public class RingingPhoneState implements PhoneState {

    @Override
    public PhoneStateName getStateName() {
        return PhoneStateName.RINGING;
    }

    @Override
    public void call(Phone phone, String targetPhoneNumber) {
        System.out.println("Позвонить нельзя: телефон уже принимает входящий звонок");
    }

    @Override
    public void receiveIncomingCall(Phone phone) {
        System.out.println("Новый входящий звонок пропущен: телефон уже звонит");
    }

    @Override
    public void answer(Phone phone) {
        System.out.println("Входящий звонок принят");
        phone.changeState(new TalkingPhoneState());
    }

    @Override
    public void endCall(Phone phone) {
        System.out.println("Входящий звонок отклонен");
        phone.changeState(new WaitingPhoneState());
    }

    @Override
    public void topUpBalance(Phone phone, BigDecimal amount) {
        phone.addBalance(amount);
        System.out.println("Баланс пополнен во время входящего звонка. Текущий баланс: " + phone.getFormattedBalance());
    }
}
