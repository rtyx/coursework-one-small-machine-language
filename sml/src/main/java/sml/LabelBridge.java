package sml;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

import static lombok.AccessLevel.PUBLIC;

/**
 * This class represents the mechanism for accessing a label
 * given that there is restricted access to the class
 *
 * @author KLM and Rafael Toledano Illán
 */
@EqualsAndHashCode
@ToString
@AllArgsConstructor(access = PUBLIC)

public class LabelBridge {
    private final Map<String, Integer> labelAddresses = new HashMap<>();

    /**
     * Adds a new label with its corresponding address.
     *
     * @param label   The label to add.
     * @param address The address associated with the label.
     */
    public void addLabel(String label, int address) {
        labelAddresses.put(label, address);
    }

    /**
     * Resolves the address of a given label.
     *
     * @param label The label to resolve.
     * @return The address associated with the label.
     * @throws IllegalArgumentException if the label does not exist.
     */
    public int resolveLabel(String label) {
        Integer address = labelAddresses.get(label);
        if (address == null) {
            throw new IllegalArgumentException("Label not found: " + label);
        }
        return address;
    }

    /**
     * Resets the labels.
     */
    public void reset() {
        labelAddresses.clear();
    }
}