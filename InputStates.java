public enum InputStates {
    LIGHTS_SWAP, // if timer <= 0, no emergency vehicles, and contains vehicle on parallel
    LIGHTS_STAY,
    EMERGENCY_TRIGGER,
    EMERGENCY_CLEAR
}
