package sml.instructions;

import sml.Instruction;
import sml.LabelBridge;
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
        int value = m.registers().register(register);
        if (value != 0) {
            LabelBridge labelBridge = new LabelBridge(m.labels());
            int targetAddress = labelBridge.resolveLabel(targetLabel);
            m.pc(targetAddress);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " branch to " + targetLabel + " if register " + register + " is not zero";
    }
}
