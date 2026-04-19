package validation;

import entity.BorrowRequestDTO;

import java.time.LocalDate;

public class DateValidator implements ConstraintValidator<ValidDateRange, BorrowRequestDTO> {
    @Override
    public boolean isValid(BorrowRequestDTO dto, ConstraintValidatorContext context) {
        if (dto.getStartDate() == null || dto.getEndDate() == null) return true;

        boolean valid = true;

        if (dto.getStartDate().isBefore(LocalDate.now())) {
            context.buildConstraintViolationWithTemplate("Ngày nhận phải ở tương lai")
                    .addPropertyNode("startDate")
                    .addConstraintViolation();
            valid = false;
        }

        if (dto.getEndDate().isBefore(dto.getStartDate())) {
            context.buildConstraintViolationWithTemplate("Ngày trả phải sau ngày nhận")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}