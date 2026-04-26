package com.session08_bai3.dto;

import com.session08_bai3.annotation.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDTO {

    /**
     * @NotNull: Xử lý bẫy khách hàng cố tình truyền null hoặc không truyền thuộc tính này
     * @Min: Xử lý bẫy khách hàng truyền số âm hoặc số nhỏ hơn 50.000
     * @MultipleOfTenThousand: Annotation do ta tự định nghĩa để giải quyết bài toán "bội số"
     */
    @NotNull(message = "Số tiền rút không được để trống")
    @Min(value = 50000, message = "Số tiền rút phải lớn hơn hoặc bằng 50.000 VNĐ")
    @MultipleOfTenThousand(message = "Số tiền rút không hợp lệ, phải là bội số của 10.000 VNĐ")
    private Long withdrawAmount;

    public WithdrawRequestDTO() {
    }

    public WithdrawRequestDTO(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
