import java.util.*;

public class DFA {
    private final Set<States> states;
    private final Set<InputStates> alphabet; //input
    private final Map<States, Map<InputStates, States>> transitionFunction;
    private final States startState;
    private final Set<States> acceptStates;

    private States currentState;
    private int timer = -1;

    public DFA() {

        states = EnumSet.allOf(States.class);

        alphabet = EnumSet.allOf(InputStates.class);

        transitionFunction = new HashMap<>();
        initializeTransitionFunction();

        startState = States.RED;
        currentState = startState;

        acceptStates = new HashSet<>();
        acceptStates.add(States.GREEN);
        acceptStates.add(States.RED);
        acceptStates.add(States.EMERGENCY_ACTIVE);
    }

    private void initializeTransitionFunction() {
        transitionFunction.put(States.RED, Map.of(
            InputStates.TIMER, States.GREEN,
            InputStates.EMERGENCY_TRIGGER, States.EMERGENCY_ACTIVE
        ));
        transitionFunction.put(States.GREEN, Map.of(
            InputStates.TIMER, States.YELLOW,
            InputStates.EMERGENCY_TRIGGER, States.EMERGENCY_ACTIVE
        ));
        transitionFunction.put(States.YELLOW, Map.of(
            InputStates.TIMER, States.RED,
            InputStates.EMERGENCY_TRIGGER, States.EMERGENCY_ACTIVE
        ));
        transitionFunction.put(States.EMERGENCY_ACTIVE, Map.of(
            InputStates.EMERGENCY_CLEAR, States.RED,
            InputStates.TIMER, States.EMERGENCY_ACTIVE
        ));
        transitionFunction.put(States.EMERGENCY_CLEARED, Map.of(
            InputStates.TIMER, States.RED
        ));
    }

    public synchronized void setTimer(int timer){
        if (timer <= 0) {
            throw new IllegalArgumentException("Timer must be greater than 0.");
        }

        this.timer = timer;
    }

    public synchronized void tick(){
        if (timer == -1) return;

        timer--;

        if (timer == 0) {
            transition(InputStates.TIMER);
            timer = -1; // Reset the timer after transition
        }
    }

    public synchronized States getCurrentState() {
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
