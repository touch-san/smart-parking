package com.smartparking.controller.admin;

import com.smartparking.domain.enums.SlotStatus;
import com.smartparking.domain.enums.SlotType;
import com.smartparking.domain.model.ParkingLevel;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;
import com.smartparking.domain.service.admin.ParkingLotAdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/parking-lots")
public class ParkingLotAdminController {
    private final ParkingLotAdminService adminService;

    public ParkingLotAdminController(ParkingLotAdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping
    public ResponseEntity<ParkingLot> createParkingLot(@RequestParam String name) {
        ParkingLot lot = adminService.createParkingLot(name);
        return ResponseEntity.ok(lot);
    }

    @DeleteMapping("/{lotId}")
    public ResponseEntity<Void> deleteParkingLot(@PathVariable Long lotId) {
        adminService.deleteParkingLot(lotId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{lotId}/levels")
    public ResponseEntity<ParkingLevel> addLevel(@PathVariable Long lotId) {
        ParkingLevel level = adminService.addLevel(lotId);
        return ResponseEntity.ok(level);
    }

    @DeleteMapping("/{lotId}/levels/{levelId}")
    public ResponseEntity<Void> removeLevel(@PathVariable Long lotId, @PathVariable Long levelId) {
        adminService.removeLevel(lotId, levelId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{lotId}/levels/{levelId}/slots")
    public ResponseEntity<ParkingSlot> addSlot(
            @PathVariable Long lotId,
            @PathVariable Long levelId,
            @RequestParam SlotType type
    ) {
        ParkingSlot slot = adminService.addSlot(lotId, levelId, type);
        return ResponseEntity.ok(slot);
    }

    @DeleteMapping("/{lotId}/levels/{levelId}/slots/{slotId}")
    public ResponseEntity<Void> removeSlot(
            @PathVariable Long lotId,
            @PathVariable Long levelId,
            @PathVariable Long slotId
    ) {
        adminService.removeSlot(lotId, levelId, slotId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{lotId}/levels/{levelId}/slots/{slotId}/status")
    public ResponseEntity<Void> updateSlotStatus(
            @PathVariable Long lotId,
            @PathVariable Long levelId,
            @PathVariable Long slotId,
            @RequestParam SlotStatus status
    ) {
        adminService.updateSlotStatus(lotId, levelId, slotId, status);
        return ResponseEntity.noContent().build();
    }
}
