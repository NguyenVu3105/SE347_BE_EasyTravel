package SE347.EasyTravel.controller;

import SE347.EasyTravel.service.ImageService;
import SE347.EasyTravel.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/image")
public class ImageController {

    @Autowired
    private S3Service s3Service;

    @Autowired
    private ImageService imageService;

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file,
                                         @RequestParam("folder") String folder,
                                         @RequestParam("name") String name) {
        try {
            String url = s3Service.uploadImage(file, folder, name);
            return ResponseEntity.ok(url);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(
            @RequestParam("folder") String folder,
            @RequestParam("name") String fileName) {
        try {
            s3Service.deleteImage(folder, fileName);
            return ResponseEntity.ok("Successfully deleted the file: " + fileName);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/auth/upload")
    public ResponseEntity<?> uploadExtra(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type,
            @RequestParam("id") int id) {
        try {
            return ResponseEntity.ok(imageService.addImage(file, type, id));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi: " + e.getMessage());
        }
    }

    @PostMapping("/auth/uploadURL")
    public ResponseEntity<?> uploadExtra(
            @RequestParam("name") String name,
            @RequestParam("type") String type,
            @RequestParam("id") int id) {
        try {
            return ResponseEntity.ok(imageService.addURLImage(type, name, id));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi: " + e.getMessage());
        }
    }

    @DeleteMapping("/auth/{id}")
    public ResponseEntity<?> deleteExtra(@PathVariable int id) {
        try {
            imageService.deleteImage(id);
            return ResponseEntity.ok("Đã xóa ảnh phụ thành công");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi xóa: " + e.getMessage());
        }
    }

}
