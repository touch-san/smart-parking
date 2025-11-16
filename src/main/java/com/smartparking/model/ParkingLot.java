package com.smartparking.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ParkingLot {
    private Long id;
    private String name;
    private List<ParkingLevel> levels = new ArrayList<>();

    public static ParkingLot deepCopy(ParkingLot original) {
        if (original == null) return null;

        ParkingLot copy = new ParkingLot();
        copy.setId(original.getId());
        copy.setName(original.getName());

        List<ParkingLevel> copiedLevels = new ArrayList<>();
        for (ParkingLevel level : original.getLevels()) {
            ParkingLevel lvlCopy = new ParkingLevel();
            lvlCopy.setId(level.getId());

            List<ParkingSlot> copiedSlots = new ArrayList<>();
            for (ParkingSlot slot : level.getSlots()) {
                ParkingSlot slotCopy = new ParkingSlot();
                slotCopy.setId(slot.getId());
                slotCopy.setSlotType(slot.getSlotType());
                slotCopy.setStatus(slot.getStatus());
                copiedSlots.add(slotCopy);
            }
            lvlCopy.setSlots(copiedSlots);
            copiedLevels.add(lvlCopy);
        }

        copy.setLevels(copiedLevels);

        return copy;
    }
}
