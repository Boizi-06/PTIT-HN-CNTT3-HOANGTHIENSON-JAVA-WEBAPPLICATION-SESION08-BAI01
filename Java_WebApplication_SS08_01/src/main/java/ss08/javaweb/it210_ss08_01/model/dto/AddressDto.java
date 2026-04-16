package ss08.javaweb.it210_ss08_01.model.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    @NotBlank(message = "Ten nguoi nhan khong duoc thieu")
    private String receiverName;
    @NotBlank(message = "Dia chi khong duoc thieu")
    private String detailedAddress;

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }
}
/*
@NotNull chỉ kiểm tra null
" " là chuỗi khoảng trắng, không phải null nên vẫn hợp lệ
 */