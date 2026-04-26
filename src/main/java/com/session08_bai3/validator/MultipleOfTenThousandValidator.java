package com.session08_bai3.validator;

import com.session08_bai3.annotation.MultipleOfTenThousand;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Lớp chứa logic xử lý cho annotation @MultipleOfTenThousand
 */
public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public void initialize(MultipleOfTenThousand constraintAnnotation) {
        // Phương thức này có thể bỏ qua nếu không cần khởi tạo gì đặc biệt từ annotation
    }

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        // [Best Practice của Bean Validation]: Xử lý bẫy null
        // Nếu giá trị null, trả về true để cho phép validation đi qua.
        // Trách nhiệm bắt lỗi Null sẽ thuộc về @NotNull. Điều này giúp các rules tách biệt hoàn toàn.
        if (value == null) {
            return true;
        }

        // Logic chính: Số tiền phải chia hết cho 10.000
        return value % 10000 == 0;
    }
}
