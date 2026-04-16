package ss08.javaweb.it210_ss08_01.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ss08.javaweb.it210_ss08_01.model.dto.AddressDto;

@RestController
@RequestMapping("/api/address")
public class UserController {
    @PostMapping("/update")
    public ResponseEntity<String> uploadAddress(@Valid @RequestBody AddressDto addressDto){
        return ResponseEntity.ok("Cap nhat dia chi thanh cong");
    }

    /*
    Thiếu @Valid → Bean Validation KHÔNG chạy
    Khi hacker gửi request thiếu field hoặc sai format:
    Spring cố bind dữ liệu → lỗi → văng Exception
    Không có xử lý → trả về 500 Internal Server Error
     */
}