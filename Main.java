import java.util.*;

public class Main {

    public static void printHelp(){
        System.out.println("Commands:");
        System.out.printf("%-30s %s%n", "Help", "Displays this help message.");
        System.out.printf("%-30s %s%n", "Status", "Displays the current status of the traffic light.");
        System.out.printf("%-30s %s%n", "Timer", "Advances the traffic light.");
        System.out.printf("%-30s %s%n", "Sensor <direction> <count>", "Updates the vehicles in NORTH, SOUTH, EAST, or WEST direction.");
        System.out.printf("%-30s %s%n", "Emergency_trigger <direction>", "Activates emergency vehicle in NORTH, SOUTH, EAST, or WEST direction.");
        System.out.printf("%-30s %s%n", "Emergency_clear", "Clears the emergency.");
        System.out.printf("%-30s %s%n", "Reset", "Resets the traffic light controller.");
        System.out.printf("%-30s %s%n", "Exit", "Exits the simulation.");

    }
    public static void main(String[] args){
       TrafficLightController trafficLightController = new TrafficLightController();

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Traffic Light Controller Simulation");
            System.out.println("-----------------------------------");

            printHelp();

            boolean running = true;

            // Continue running until the user exits.
            while (running) {

                System.out.print("\nEnter command: ");

                String command = scanner.nextLine().trim().toUpperCase(Locale.ROOT);

                if (command.isEmpty()) {
                    System.out.println("No command entered. Type 'HELP' for a list of commands.");
                    continue;
                }

                String[] parts = command.split("\\s+");

                switch (parts.length){
                    case 1:
                        switch (command) {
                            case "HELP":
                                printHelp();
                                break;
                            case "STATUS":
                                trafficLightController.printStatus();
                                break;
                            case "EXIT":
                                System.out.println("Simulation ended.");
                                running = false;
                                break;
                            case "TIMER":
                                trafficLightController.transition(InputStates.TIMER, null);
                                trafficLightController.printStatus();
                                break;
                            case "EMERGENCY_CLEAR":
                                trafficLightController.transition(InputStates.EMERGENCY_CLEAR, null);
                                trafficLightController.printStatus();
                                break;
                            case "RESET":
                                trafficLightController.reset();
                                System.out.println("Traffic light controller has been reset.");
                                break;
                            default:
                                System.out.println("Invalid command. Type 'HELP' for a list of commands.");
                                break;
                        }
                        break;
                    case 2:
                        if (parts[0].equals("EMERGENCY_TRIGGER")) {
                            try {
                                Direction direction = Direction.valueOf(parts[1]);
                                trafficLightController.transition(InputStates.EMERGENCY_TRIGGER, direction);
                                trafficLightController.printStatus();
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid direction. Please enter NORTH, SOUTH, EAST, or WEST.");
                            }
                        } 
                        else {
                            System.out.println("Invalid command. Type 'HELP' for a list of commands.");
                        }
                        break;
                    case 3:
                        if (parts[0].equals("SENSOR")) {
                            try {
                                Direction direction = Direction.valueOf(parts[1]);
                                int vehicleCount = Integer.parseInt(parts[2]);

                                trafficLightController.updateSensor(direction, vehicleCount);
                                System.out.println("Added " + vehicleCount + " vehicles in " + direction + " direction.");
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid direction or vehicle count. Please enter a valid direction and integer count.");
                            }
                        } 
                        else {
                            System.out.println("Invalid command. Type 'HELP' for a list of commands.");
                        }
                        break;
                    default:
                        System.out.println("Invalid command format. Type 'HELP' for a list of commands.");
                }
            }

            scanner.close();
        }
    }
}
