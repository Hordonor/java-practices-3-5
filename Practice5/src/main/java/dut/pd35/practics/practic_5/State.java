package dut.pd35.practics.practic_5;

public enum State {
    S("S"),
    ONE("1"),
    TWO("2"),
    THREE("3"),
    F("F");

    private final String title;

    State(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
