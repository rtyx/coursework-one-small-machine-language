package sml.instructions;

import sml.Instruction;
import sml.Machine;

public class OutInstruction extends Instruction {
    private final int register;

    public OutInstruction(String label, int register) {
        super(label, "out");
        this.register = register;
    }

    @Override
    public void execute(Machine m) {
        var value = m.registers().register(register);
        System.out.println("Output from register " + register + ": " + value);
    }

    @Override
    public String toString() {
        return super.toString() + " output the contents of register " + register;
    }
}
