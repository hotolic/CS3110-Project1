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
- **Q(Set of States):** Red, Green, Yellow, Emergency Active, and Emergency Cleared.
- **Σ(Set of Inputs):** Timer, sensor, emergency trigger, and emergency clear.
- **δ(Transition Function):** Determines the next state based on the current state and input.
- **q₀(Initial State):** Starts in Red state until a state transition. 
- **F(Set of Accepting States):** Red, Green, and Emergency Active.
