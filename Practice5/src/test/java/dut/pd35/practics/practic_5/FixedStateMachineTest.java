package dut.pd35.practics.practic_5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FixedStateMachineTest {
    private final StateMachine machine = new FixedStateMachine();

    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TTTTEST", "TETEST", "TETTEST", "TETETEST", "abcTTESTabc"})
    void testFixedCases(String text) {
        assertEquals(State.F, machine.process(text));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TEST", "abcTESTabc", "abcTEST", "TESTabc", "TESTTEST"})
    void testWordFound(String text) {
        assertEquals(State.F, machine.process(text));
    }

    @ParameterizedTest
    @CsvSource({
            "'', S",
            "abc, S",
            "TT, ONE",
            "TET, ONE",
            "TTE, TWO",
            "abcTES, THREE",
            "TESS, S",
            "TTESaT, ONE"
    })
    void testWordNotFound(String text, State expected) {
        assertEquals(expected, machine.process(text));
    }
}
