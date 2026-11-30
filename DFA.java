import java.util.*;

public class DFA {
    private final Set<States> states;
    private final Set<Character> alphabet; //input
    private final Map<States, Map<Character, States>> transitionFunction;
    private final States startState;
    private final Set<States> acceptStates;

    public DFA(Set<States> states, Set<Character> alphabet,
               Map<States, Map<Character, States>> transitionFunction) {

        this.states = new HashSet<>(states);
        this.alphabet = new HashSet<>(alphabet);
        this.transitionFunction = new HashMap<>(transitionFunction);

        startState = States.RED;

        acceptStates = new HashSet<>();
        acceptStates.add(States.Green);
        acceptStates.add(States.RED);
        acceptStates.add(States.Emergency_Active);
    }
}
