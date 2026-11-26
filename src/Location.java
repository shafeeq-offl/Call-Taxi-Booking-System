public enum Location {
    A(0),
    B(15),
    C(30),
    D(45),
    E(60),
    F(75);

    private final int value;

    Location(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
