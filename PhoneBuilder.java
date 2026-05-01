package phone;

import java.math.BigDecimal;

public class PhoneBuilder {

    private static final double MIN_INCOMING_CALL_PROBABILITY = 0.0;
    private static final double MAX_INCOMING_CALL_PROBABILITY = 1.0;

    private String phoneNumber = "";
    private BigDecimal balance = BigDecimal.ZERO;
    private double incomingCallProbability = MIN_INCOMING_CALL_PROBABILITY;
    private PhoneState state = new WaitingPhoneState();

    public PhoneBuilder withPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public PhoneBuilder withBalance(BigDecimal balance) {
        this.balance = balance;
        return this;
    }

    public PhoneBuilder withIncomingCallProbability(double incomingCallProbability) {
        this.incomingCallProbability = incomingCallProbability;
        return this;
    }

    public PhoneBuilder withState(PhoneState state) {
        this.state = state;
        return this;
    }

    public Phone build() {
        validatePhoneNumber();
        validateIncomingCallProbability();
        PhoneState initialState = getInitialState();
        return new Phone(phoneNumber, balance, incomingCallProbability, initialState);
    }

    private void validatePhoneNumber() {
        if (phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Номер телефона не может быть пустым");
        }
    }

    private void validateIncomingCallProbability() {
        if (incomingCallProbability < MIN_INCOMING_CALL_PROBABILITY
                || incomingCallProbability > MAX_INCOMING_CALL_PROBABILITY) {
            throw new IllegalArgumentException("Вероятность входящего звонка должна быть в диапазоне от 0 до 1");
        }
    }

    private PhoneState getInitialState() {
        if (balance.signum() < 0) {
            return new BlockedPhoneState();
        }
        return state;
    }
}
