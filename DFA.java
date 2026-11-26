import java.util.*;

public class DFA {
    private final Set<String> states;
    private final Set<Character> alphabet;
    private final Map<String, Map<Character, String>> transitionFunction;
    private final String startState;
    private final Set<String> acceptStates;

    public DFA(Set<String> states, Set<Character> alphabet,
               Map<String, Map<Character, String>> transitionFunction,
               String startState, Set<String> acceptStates) {
        // Validate inputs
        if (!states.contains(startState)) {
            throw new IllegalArgumentException("Start state must be in states set.");
        }
        if (!states.containsAll(acceptStates)) {
            throw new IllegalArgumentException("Accept states must be in states set.");
        }

        this.states = new HashSet<>(states);
        this.alphabet = new HashSet<>(alphabet);
        this.transitionFunction = new HashMap<>(transitionFunction);
        this.startState = startState;
        this.acceptStates = new HashSet<>(acceptStates);
    }
}
