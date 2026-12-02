import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        DFA dfa = new DFA();

        try (Scanner scanner = new Scanner(System.in)) {

            // Initialize the traffic light to its starting state.
            dfa.reset();

            System.out.println("Traffic Light Controller Simulation");
            System.out.println("-----------------------------------");

            // Continue running until the user exits.
            while (true) {

                System.out.println("\nCurrent State: " + dfa.getCurrentState());
                System.out.println("Accepting State: " + dfa.isAcceptState());

                System.out.println("\nAvailable Commands:");
                System.out.println("lights_swap");
                System.out.println("lights_stay");
                System.out.println("emergency_trigger");
                System.out.println("emergency_clear");
                System.out.println("reset");
                System.out.println("exit");

                System.out.print("\nEnter command: ");

                String command = scanner.nextLine().trim().toUpperCase(Locale.ROOT);

                // Exit the simulation.
                if (command.equals("EXIT")) {
                    System.out.println("Simulation ended.");
                    break;
                }

                // Reset the traffic light to red.
                if (command.equals("RESET")) {
                    dfa.reset();
                    System.out.println("Simulation reset.");
                    continue;
                }
                // Process the input using the DFA.
                try {
                    InputStates input = InputStates.valueOf(command);

                    // Store the state before the transition.
                    States previousState = dfa.getCurrentState();
                
                    dfa.transition(input);
                
                    // Display the transition result.
                    System.out.println("\nTransition: " + previousState
                            + " -> " + dfa.getCurrentState());
                
                    System.out.println("Input: " + input);
                    
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            scanner.close();
        }
    }
}
