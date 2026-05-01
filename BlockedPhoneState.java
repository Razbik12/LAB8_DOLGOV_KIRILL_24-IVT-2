package phone;

import java.math.BigDecimal;

public class BlockedPhoneState implements PhoneState {

    @Override
    public PhoneStateName getStateName() {
        return PhoneStateName.BLOCKED;
    }

    @Override
    public void call(Phone phone, String targetPhoneNumber) {
        System.out.println("Позвонить нельзя: телефон заблокирован");
    }

    @Override
    public void receiveIncomingCall(Phone phone) {
        System.out.println("Входящий звонок недоступен: телефон заблокирован");
    }

    @Override
    public void answer(Phone phone) {
        System.out.println("Ответить нельзя: телефон заблокирован");
    }

    @Override
    public void endCall(Phone phone) {
        System.out.println("Завершить разговор нельзя: телефон заблокирован");
    }

    @Override
    public void topUpBalance(Phone phone, BigDecimal amount) {
        phone.addBalance(amount);
        System.out.println("Баланс пополнен на " + amount + ". Текущий баланс: " + phone.getFormattedBalance());
        if (phone.hasNegativeBalance()) {
            System.out.println("Баланс все еще отрицательный. Телефон остается заблокированным.");
            return;
        }
        phone.changeState(new WaitingPhoneState());
    }
}
