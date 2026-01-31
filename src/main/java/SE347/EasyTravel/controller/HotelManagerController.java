package SE347.EasyTravel.controller;

import SE347.EasyTravel.entity.Hotel;
import SE347.EasyTravel.entity.Room;
import SE347.EasyTravel.service.HotelManagerService;
import SE347.EasyTravel.service.HotelService;
import SE347.EasyTravel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;

@RestController
@RequestMapping("/hotel_manager")
public class HotelManagerController {

    @Autowired
    private HotelManagerService managerService;
    @Autowired
    private HotelService hotelService;
    @Autowired
    private RoomService roomService;

    @GetMapping("/my-hotel")
    public ResponseEntity<?> getMyHotel(Principal principal) {
        return ResponseEntity.ok(managerService.getHotelByManager(principal.getName()));
    }

    @GetMapping("/bookings")
    public ResponseEntity<?> getBookings(
            Principal principal,
            @RequestParam int month,
            @RequestParam int year,
            Pageable pageable) {
        return ResponseEntity.ok(managerService.getMonthlyBookings(principal.getName(), month, year, pageable));
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStats(Principal principal, @RequestParam int month, @RequestParam int year) {
        return ResponseEntity.ok(managerService.getMonthlyStats(principal.getName(), month, year));
    }

//    @GetMapping("/test-user")
//    public String test(Principal principal) {
//        if (principal == null) return "Principal is NULL (Chưa login)";
//        return "Username hiện tại là: " + principal.getName();
//    }
    @PutMapping("/update-hotel")
    public ResponseEntity<?> updateHotelByManager(
            @RequestPart("hotel") Hotel hotel,
            @RequestPart(value = "file", required = false) MultipartFile file,
            Principal principal
    ) {
        try {
            Hotel updated = hotelService.updateHotelByManagerUsername(
                    principal.getName(),
                    hotel,
                    file
            );
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
    @PostMapping("/rooms")
    public ResponseEntity<?> saveOrUpdateRoom(
            @RequestPart("room") Room room,
            @RequestPart(value = "bedFile", required = false) MultipartFile bedFile,
            @RequestPart(value = "wcFile", required = false) MultipartFile wcFile,
            Principal principal
    ) {
        try {
            return ResponseEntity.ok(
                    roomService.saveOrUpdateRoomByManager(
                            principal.getName(),
                            room,
                            bedFile,
                            wcFile
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @DeleteMapping("/rooms/{roomId}")
    public ResponseEntity<?> deleteRoom(
            @PathVariable int roomId,
            Principal principal
    ) {
        try {
            roomService.deleteRoomByManager(principal.getName(), roomId);
            return ResponseEntity.ok("Xóa phòng thành công");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }
}
