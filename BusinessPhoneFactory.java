package phone;

import java.math.BigDecimal;

public class BusinessPhoneFactory extends PhoneFactory {

    private static final BigDecimal START_BALANCE = new BigDecimal("100.00");
    private static final double INCOMING_CALL_PROBABILITY = 1.0;

    @Override
    protected Phone createConfiguredPhone(String phoneNumber) {
        return new PhoneBuilder()
                .withPhoneNumber(phoneNumber)
                .withBalance(START_BALANCE)
                .withIncomingCallProbability(INCOMING_CALL_PROBABILITY)
                .build();
    }
}
