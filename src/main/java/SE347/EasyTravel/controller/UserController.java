package SE347.EasyTravel.controller;

import SE347.EasyTravel.entity.Comment;
import SE347.EasyTravel.entity.User;
import SE347.EasyTravel.service.CommentService;
import SE347.EasyTravel.service.UserControlService;
import SE347.EasyTravel.service.UserInterfaceService;
import SE347.EasyTravel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable; // Sửa lại import này
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;

@RestController
public class UserController {

    @Autowired
    private UserControlService userService;

    @Autowired
    private CommentService commentService;

//    @GetMapping("/admin/users/search")
//    public ResponseEntity<Page<User>> searchUsers(
//            @RequestParam(required = false) String role,
//            @RequestParam(required = false) String status,
//            Pageable pageable) {
//        return ResponseEntity.ok(userService.searchUsers(role, status, pageable));
//    }
    @PostMapping("/admin/users/save")
    public ResponseEntity<?> saveOrUpdate(
            @RequestPart("user") User user,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        try {
            return ResponseEntity.ok(userService.saveOrUpdate(user, file));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Lỗi: " + e.getMessage());
        }
    }
    @PutMapping("/admin/users/update/{id}")
    public ResponseEntity<?> updateByAdmin(
            @PathVariable int id,
            @RequestPart("user") User user,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        try {
            return ResponseEntity.ok(userService.updateByAdmin(id, user, file));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi update admin: " + e.getMessage());
        }
    }
    @PutMapping("/account/update/my-profile")
    public ResponseEntity<?> updateOwnProfile(
            @RequestPart("user") User user,
            @RequestPart(value = "file", required = false) MultipartFile file,
            Principal principal) {
        try {
            return ResponseEntity.ok(userService.updateOwnProfile(principal.getName(), user, file));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi update profile: " + e.getMessage());
        }
    }
    @DeleteMapping("/admin/users/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("Đã xóa user thành công!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi xóa: " + e.getMessage());
        }
    }
    @DeleteMapping("/account/delete-mine")
    public ResponseEntity<?> deleteOwnAccount(Principal principal) {
        try {
            userService.deleteOwnAccount(principal.getName());
            return ResponseEntity.ok("Tài khoản của bạn đã được xóa thành công.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi: " + e.getMessage());
        }
    }
    @PostMapping("/auth/comments/add")
    public ResponseEntity<?> addComment(
            @RequestParam String content,
            @RequestParam int blogId,
            Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(401).body("Bạn cần đăng nhập để bình luận");
        }
        Comment savedComment = commentService.saveComment(content, blogId, principal.getName());
        return ResponseEntity.ok(savedComment);
    }
    @PutMapping("/auth/comments/{commentId}")
    public ResponseEntity<?> updateComment(
            @PathVariable int commentId,
            @RequestBody String content,
            Principal principal) {

        try {
            Comment updated = commentService.updateComment(commentId, content, principal.getName());
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }
    @DeleteMapping("/auth/comments/{commentId}")
    public ResponseEntity<?> deleteComment(
            @PathVariable int commentId,
            Principal principal) {
        try {
            commentService.deleteComment(commentId, principal.getName());
            return ResponseEntity.ok("Đã xóa bình luận thành công");
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

}