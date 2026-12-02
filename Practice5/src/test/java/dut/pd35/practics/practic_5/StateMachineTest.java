package dut.pd35.practics.practic_5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class StateMachineTest {
    private final StateMachine machine = new StateMachine();

    @ParameterizedTest
    @ValueSource(strings = {"TEST", "abcTESTabc", "abcTEST", "TESTabc", "TESTTEST", "TEST TES", "abTEcTEST"})
    void testWordFound(String text) {
        assertEquals(State.F, machine.process(text));
    }

    @ParameterizedTest
    @CsvSource({
            "'', S",
            "abc, S",
            "test, S",
            "T, ONE",
            "abcT, ONE",
            "abcTE, TWO",
            "abcTES, THREE",
            "TabEST, ONE",
            "TEaST, ONE",
            "TESaT, ONE",
            "EST, ONE"
    })
    void testWordNotFound(String text, State expected) {
        assertEquals(expected, machine.process(text));
    }

    @ParameterizedTest
    @CsvSource({
            "S, T, ONE",     "S, E, S",     "S, S, S",       "S, x, S",
            "ONE, T, S",     "ONE, E, TWO", "ONE, S, S",     "ONE, x, S",
            "TWO, T, S",     "TWO, E, S",   "TWO, S, THREE", "TWO, x, S",
            "THREE, T, F",   "THREE, E, S", "THREE, S, S",   "THREE, x, S",
            "F, T, F",       "F, E, F",     "F, S, F",       "F, x, F"
    })
    void testTransitions(State current, char symbol, State expected) {
        assertEquals(expected, machine.nextState(current, symbol));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "abcTTESTabc"})
    void testWordMissedByDiagram(String text) {
        assertNotEquals(State.F, machine.process(text));
    }
}
