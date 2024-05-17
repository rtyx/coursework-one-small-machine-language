package sml.instructions;

import sml.Instruction;
import sml.Machine;

/**
 * This class represents the BnzInstruction for the SML machine.
 */
public class BnzInstruction extends Instruction {
    private final int register;
    private final String targetLabel;

    public BnzInstruction(String label, int register, String targetLabel) {
        super(label, "bnz");
        this.register = register;
        this.targetLabel = targetLabel;
    }

    @Override
    public void execute(Machine m) {
        if (m.registers().register(register) != 0) {
            int targetIndex = m.labels().indexOf(targetLabel);
            if (targetIndex != -1) {
                m.pc(targetIndex);
            } else {
                throw new IllegalArgumentException("Target label not found: " + targetLabel);
            }
        }
    }

    @Override
    public String toString() {
        return super.toString() + " branch to " + targetLabel + " if register " + register + " is not zero";
    }
}
