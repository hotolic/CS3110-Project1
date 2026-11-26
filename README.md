# Traffic Light Controller DFA
CS3110 Group Project that uses a DFA to simulate a traffic light controller with emergency vehicle priority. 
## Features:
- Cycle between red, green, and yellow lights.
- Handle timer and traffic sensor inputs.
- Give priority to emergency vehicles when detected.
- Return to normal operation after an emergency clears.
- Accept inputs through a command-line interface.
- Handle invalid inputs with clear error messages. 
## DFA Design:
The controller follows the five-tuple DFA representation: **M = (Q, Σ, δ, q₀, F)**.
- **Q (Set of States):** 'Red', 'Green', 'Yellow', 'Emergency_Active', and 'Emergency_Cleared'.
- **Σ (Set of Inputs):** 'timer', 'sensor', 'emergency_trigger', and 'emergency_clear'.
- **δ (Transition Function):** Determines the controller's next move based on the current state and input.
- **q₀ (Initial State):** Controller starts in 'Red' state until a state transition. 
- **F (Set of Accepting States):** 'Red', 'Green', and 'Emergency_Active'.
## To Run: TBD
