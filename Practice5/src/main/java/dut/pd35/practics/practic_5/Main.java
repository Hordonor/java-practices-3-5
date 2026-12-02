package dut.pd35.practics.practic_5;

public class Main {
    public static void main(String[] args) {
        StateMachine machine = new StateMachine();
        StateMachine fixedMachine = new FixedStateMachine();

        String[] examples = {"abcTESTabc", "abcTES", "TTEST", "TETEST"};
        for (String text : examples) {
            System.out.println("\"" + text + "\" за діаграмою -> " + machine.process(text)
                    + ", виправлений -> " + fixedMachine.process(text));
        }
    }
}
