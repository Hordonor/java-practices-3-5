package dut.pd35.practics.practic_5;

public class StateMachine {

    public State process(String text) {
        State state = State.S;
        for (char symbol : text.toCharArray()) {
            state = nextState(state, symbol);
        }
        return state;
    }

    protected State nextState(State state, char symbol) {
        switch (state) {
            case S:
                return symbol == 'T' ? State.ONE : State.S;
            case ONE:
                return symbol == 'E' ? State.TWO : State.S;
            case TWO:
                return symbol == 'S' ? State.THREE : State.S;
            case THREE:
                return symbol == 'T' ? State.F : State.S;
            default:
                return State.F;
        }
    }
}
