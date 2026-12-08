import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

    private final Map<Direction, DFA> intersections = new EnumMap<>(Direction.class);



    public static void main(String[] args){
        Main main = new Main();

        DFA NS_dfa = main.intersections.get(Direction.NORTHSOUTH);
        DFA EW_dfa = main.intersections.get(Direction.EASTWEST);

        ScheduledExecutorService scheduler = (ScheduledExecutorService) Executors.newSingleThreadExecutor();

        scheduler.scheduleAtFixedRate(NS_dfa::tick, 1, 1, TimeUnit.SECONDS); // Start the timer ticking every second
        scheduler.scheduleAtFixedRate(EW_dfa::tick, 1, 1, TimeUnit.SECONDS); // Start the timer ticking every second

        try (Scanner scanner = new Scanner(System.in)) {

            // Initialize the traffic light to its starting state.
            for (DFA dfa : main.intersections.values()) {
                dfa.reset();
            }

            System.out.println("Traffic Light Controller Simulation");
            System.out.println("-----------------------------------");

            // Continue running until the user exits.
            while (true) {

                Direction currentDirection = Direction.NORTHSOUTH; // Current direction being controlled, can be changed based on user input if needed.
                Direction oppositeDirection = currentDirection == Direction.NORTHSOUTH ? Direction.EASTWEST : Direction.NORTHSOUTH;
                

                System.out.println("\nAvailable Commands:");
                System.out.println("1 for NORTHSOUTH direction, 2 for EASTWEST direction");
                System.out.println("timer <seconds>"); // Command needs to be "timer <seconds>" to set the timer for the traffic light.
                System.out.println("emergency_trigger");
                System.out.println("emergency_clear");
                System.out.println("reset");
                System.out.println("exit");

                System.out.print("\nEnter command: ");

                String command = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
                String[] parts = command.split(" ");

                

                // Exit the simulation.
                if (command.equals("EXIT")) {
                    System.out.println("Simulation ended.");
                    break;
                }

                // Timer Command: Set the timer for the traffic light.
                if (parts[0].equals("timer") && parts.length == 2) {
                    try {
                        int timerValue = Integer.parseInt(parts[1]);

                        if (currentDirection == Direction.NORTHSOUTH) {
                            NS_dfa.setTimer(timerValue);
                        } else {
                            EW_dfa.setTimer(timerValue);
                        }
                        
                        System.out.println("Timer set to " + timerValue + " seconds for " + currentDirection + " direction.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid timer value. Please enter a valid integer.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    continue; // Skip the rest of the loop and prompt for the next command.
            }
            scanner.close();
        }
    }
}
