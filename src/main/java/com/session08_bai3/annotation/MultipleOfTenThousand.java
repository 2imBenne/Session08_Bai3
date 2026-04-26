package com.session08_bai3.annotation;

import com.session08_bai3.validator.MultipleOfTenThousandValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Custom annotation để kiểm tra xem một số có phải là bội số của 10.000 hay không.
 * Đặc thù áp dụng cho các giao dịch ngân hàng, máy ATM.
 */
@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Target({FIELD, PARAMETER})
@Retention(RUNTIME)
public @interface MultipleOfTenThousand {
    String message() default "Số tiền rút phải là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
