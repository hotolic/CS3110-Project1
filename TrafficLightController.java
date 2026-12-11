import java.util.*;

public class TrafficLightController {
    private final Set<States> states = EnumSet.allOf(States.class);
    private final Set<InputStates> alphabet = EnumSet.allOf(InputStates.class); // input
    private final Map<States, Map<InputStates, States>> transitionFunction;
    private final States startState;
    private final Set<States> acceptStates;

    private final Map<Direction, Integer> waitingVehicles = new EnumMap<>(Direction.class);

    private States currentState;

    private Direction greenDirection;
    private Direction emergencyDirection;

    public TrafficLightController() {
        transitionFunction = new HashMap<>();
        initializeTransitionFunction();

        startState = States.RED;
        currentState = startState;

        acceptStates = new HashSet<>();
        acceptStates.add(States.GREEN);
        acceptStates.add(States.RED);
        acceptStates.add(States.EMERGENCY_ACTIVE);

        for (Direction direction : Direction.values()) {
            waitingVehicles.put(direction, 0);
        }

        greenDirection = null;
        emergencyDirection = null;
    }

    private void initializeTransitionFunction() {
        transitionFunction.put(
            States.RED, 
            Map.of(
                InputStates.TIMER, States.GREEN,
                InputStates.EMERGENCY_TRIGGER, States.EMERGENCY_ACTIVE));

        transitionFunction.put(
            States.GREEN, 
            Map.of(
                InputStates.TIMER, States.YELLOW,
                InputStates.EMERGENCY_TRIGGER, States.EMERGENCY_ACTIVE));

        transitionFunction.put(
            States.YELLOW, 
            Map.of(
                InputStates.TIMER, States.RED,
                InputStates.EMERGENCY_TRIGGER, States.EMERGENCY_ACTIVE));

        transitionFunction.put(
            States.EMERGENCY_ACTIVE, 
            Map.of(
                InputStates.EMERGENCY_CLEAR, States.RED,
                InputStates.TIMER, States.EMERGENCY_ACTIVE));
    }

    public States getCurrentState() {
        return currentState;
    }

    public Direction getGreenDirection() {
        return greenDirection;
    }

    public Direction getEmergencyDirection() {
        return emergencyDirection;
    }

    public boolean isAcceptState() {
        return acceptStates.contains(currentState);
    }

    public boolean canMove(Direction direction){
        if (currentState == States.EMERGENCY_ACTIVE){
            return direction == emergencyDirection;
        }

        return currentState == States.GREEN && direction == greenDirection;
    }

    public void reset() {
        currentState = startState;

        greenDirection = null;
        emergencyDirection = null;

        for (Direction direction : Direction.values()) {
            waitingVehicles.put(direction, 0);
        }
    }

    public void updateSensor(Direction direction, int vehicles) {
        waitingVehicles.put(direction, waitingVehicles.get(direction) + vehicles);
    }

    public void transition(InputStates input, Direction direction) {

        if (input == InputStates.EMERGENCY_TRIGGER){
            emergencyDirection = direction;
            greenDirection = direction;
        }

        if (input == InputStates.EMERGENCY_CLEAR){
            emergencyDirection = null;
            greenDirection = null;
        }

        // Current state
        Map<InputStates, States> transitions = transitionFunction.get(currentState);

        // New state after input is applied
        currentState = transitions.get(input);

        switch (currentState){
            case RED:
                greenDirection = null;
                break;
            case GREEN:
                greenDirection = chooseDirection();

                System.out.println(waitingVehicles.get(greenDirection) + " vehicles passed in " + greenDirection + " direction.");
                waitingVehicles.put(greenDirection, 0);
                break;
            case YELLOW:
                greenDirection = null;
                break;
            case EMERGENCY_ACTIVE:
                System.out.println(waitingVehicles.get(greenDirection) + " vehicles passed in " + greenDirection + " direction.");
                waitingVehicles.put(emergencyDirection, 0);
                break;
        }
    }

    public void printStatus(){
        System.out.println("Current State: " + currentState);
        System.out.println("Green Direction: " + (greenDirection != null ? greenDirection : "None"));
        System.out.println("Emergency Direction: " + (emergencyDirection != null ? emergencyDirection : "None"));
        System.out.println("Waiting Vehicles: " + waitingVehicles);
    }

    private Direction chooseDirection(){
        for (Direction direction : Direction.values()) {
            if (waitingVehicles.get(direction) > 0) {
                return direction;
            }
        }

        return Direction.NORTH; // Default direction if no vehicles are waiting
    }
}
