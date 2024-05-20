package sml.instructions;

import sml.Instruction;
import sml.Machine;

public class DivInstruction extends Instruction {
    private final int result;
    private final int register1;
    private final int register2;

    public DivInstruction(String label, int result, int register1, int register2) {
        super(label, "div");
        this.result = result;
        this.register1 = register1;
        this.register2 = register2;
    }

    @Override
    public void execute(Machine m) {
        var value1 = m.registers().register(register1);
        var value2 = m.registers().register(register2);
        if (value2 != 0) {
            m.registers().register(result, value1 / value2);
        } else {
            throw new ArithmeticException("Division by zero");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " store in register " + result + " the contents of register " + register1
                + " divided by the contents of register " + register2;
    }
}
