import java.util.*;

public class DFA {
    private final Set<States> states;
    private final Set<InputStates> alphabet; //input
    private final Map<States, Map<InputStates, States>> transitionFunction;
    private final States startState;
    private final Set<States> acceptStates;

    private States currentState;

    public DFA() {

        states = EnumSet.allOf(States.class);

        alphabet = EnumSet.allOf(InputStates.class);

        transitionFunction = new HashMap<>();
        initializeTransitionFunction();

        startState = States.RED;

        acceptStates = new HashSet<>();
        acceptStates.add(States.GREEN);
        acceptStates.add(States.RED);
        acceptStates.add(States.EMERGENCY_ACTIVE);
    }

    private void initializeTransitionFunction() {
        transitionFunction.put(States.RED, Map.of(
            InputStates.LIGHTS_SWAP, States.GREEN,
            InputStates.LIGHTS_STAY, States.RED
        ));
    }

    public States getCurrentState() {
        return currentState;
    }

    public void reset() {
        currentState = startState;
    }

    public boolean isAcceptState() {
        return acceptStates.contains(currentState);
    }

    public void transition(InputStates input) {
        Map<InputStates, States> transitions = transitionFunction.get(currentState);

        if (transitions == null || !transitions.containsKey(input)) {
            throw new IllegalArgumentException(
                    "No transition exists for " + currentState + " with " + input);
        }

        currentState = transitions.get(input);
    }
}
