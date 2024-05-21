package sml;

import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * This class represents the mechanism for accessing a label
 * given that there is restricted access to the class
 *
 * @author KLM and Rafael Toledano Illán
 */
@EqualsAndHashCode
@ToString
public class LabelBridge {
    private final Labels labels;

    /**
     * Constructs a LabelBridge with associated Labels.
     *
     * @param labels The Labels object associated with this bridge.
     */
    public LabelBridge(Labels labels) {
        this.labels = labels;
    }

    /**
     * Resolves the index of a given label.
     *
     * @param label The label to resolve.
     * @return The index of the label.
     * @throws IllegalArgumentException if the label does not exist.
     */
    public int resolveLabel(String label) {
        int index = labels.indexOf(label);
        if (index == -1) {
            throw new IllegalArgumentException("Label not found: " + label);
        }
        return index;
    }

    /**
     * Adds a new label and returns its index in the Labels list.
     *
     * @param label The label to add.
     * @return The index of the newly added label.
     */
    public int addLabel(String label) {
        return labels.addLabel(label);
    }

    /**
     * Resets the labels.
     */
    public void reset() {
        labels.reset();
    }
}
