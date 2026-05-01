package phone;

public enum PhoneStateName {
    WAITING("Ожидание"),
    RINGING("Звонок"),
    TALKING("Разговор"),
    BLOCKED("Заблокирован");

    private final String displayName;

    PhoneStateName(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
