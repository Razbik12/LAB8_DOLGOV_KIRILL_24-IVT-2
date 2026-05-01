package phone;

public abstract class PhoneFactory {

    public Phone createPhone(String phoneNumber) {
        return createConfiguredPhone(phoneNumber);
    }

    protected abstract Phone createConfiguredPhone(String phoneNumber);
}
