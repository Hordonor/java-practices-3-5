package dut.pd35.practics.practic_5;

public class FixedStateMachine extends StateMachine {

    @Override
    protected State nextState(State state, char symbol) {
        if (symbol == 'T' && (state == State.ONE || state == State.TWO)) {
            return State.ONE;
        }
        return super.nextState(state, symbol);
    }
}
