package phone;

import java.math.BigDecimal;

public class WaitingPhoneState implements PhoneState {

    @Override
    public PhoneStateName getStateName() {
        return PhoneStateName.WAITING;
    }

    @Override
    public void call(Phone phone, String targetPhoneNumber) {
        System.out.println("Телефон " + phone.getPhoneNumber() + " звонит на номер " + targetPhoneNumber);
        phone.writeOffCallPrice();
        System.out.println("С баланса списана стоимость звонка. Баланс: " + phone.getFormattedBalance());
        if (phone.hasNegativeBalance()) {
            System.out.println("Баланс стал отрицательным. Телефон заблокирован.");
            phone.changeState(new BlockedPhoneState());
            return;
        }
        phone.changeState(new TalkingPhoneState());
    }

    @Override
    public void receiveIncomingCall(Phone phone) {
        System.out.println("На телефон " + phone.getPhoneNumber() + " поступил входящий звонок");
        phone.changeState(new RingingPhoneState());
    }

    @Override
    public void answer(Phone phone) {
        System.out.println("Ответить нельзя: входящего звонка нет");
    }

    @Override
    public void endCall(Phone phone) {
        System.out.println("Завершить разговор нельзя: телефон находится в ожидании");
    }

    @Override
    public void topUpBalance(Phone phone, BigDecimal amount) {
        phone.addBalance(amount);
        System.out.println("Баланс пополнен на " + amount + ". Текущий баланс: " + phone.getFormattedBalance());
    }
}
