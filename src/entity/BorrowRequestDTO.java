package entity;

import java.time.LocalDate;

public class BorrowRequestDTO {
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "^[A-Za-z]{2}\\d+$", message = "Mã SV không hợp lệ")
    private String studentCode;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Min(value = 1, message = "Số lượng phải > 0")
    private int quantity;

    @NotNull(message = "Ngày nhận không được để trống")
    private LocalDate startDate;

    @NotNull(message = "Ngày trả không được để trống")
    private LocalDate endDate;

    @NotBlank(message = "Lý do không được để trống")
    private String reason;

    private Long equipmentId;
}