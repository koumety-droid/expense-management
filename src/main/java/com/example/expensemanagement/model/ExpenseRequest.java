package com.example.expensemanagement.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * 経費申請1件分の情報を保持する。
 */
public class ExpenseRequest {
    @NotBlank
    private String applicantName; // 経費申請者名
    @NotBlank
    private String employeeId; // 社員番号
    @NotBlank
    private String expenseCategory; // 経費項目ジャンル
    @Size(max = 100)
    private String otherCategoryName; // その他経費項目名
    @NotBlank
    @Size(max = 500)
    private String purpose; // 使用理由
    @NotNull
    @Positive
    private BigDecimal amount; // 金額
    @NotNull
    private LocalDate paymentDate; // 支払日
    @NotNull
    private LocalDate usageDate; // 利用日

    /**
     * 経費申請者名を取得する。
     *
     * @return 経費申請者名
     */
    public String getApplicantName() {
        return applicantName;
    }

    /**
     * 経費申請者名を設定する。
     *
     * @param applicantName 経費申請者名
     */
    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    /**
     * 社員番号を取得する。
     *
     * @return 社員番号
     */
    public String getEmployeeId() {
        return employeeId;
    }

    /**
     * 社員番号を設定する。
     *
     * @param employeeId 社員番号
     */
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * 経費項目ジャンルを取得する。
     *
     * @return 経費項目ジャンル
     */
    public String getExpenseCategory() {
        return expenseCategory;
    }

    /**
     * 経費項目ジャンルを設定する。
     *
     * @param expenseCategory 経費項目ジャンル
     */
    public void setExpenseCategory(String expenseCategory) {
        this.expenseCategory = expenseCategory;
    }

    /**
     * その他経費項目名を取得する。
     *
     * @return その他経費項目名
     */
    public String getOtherCategoryName() {
        return otherCategoryName;
    }

    /**
     * その他経費項目名を設定する。
     *
     * @param otherCategoryName その他経費項目名
     */
    public void setOtherCategoryName(String otherCategoryName) {
        this.otherCategoryName = otherCategoryName;
    }

    /**
     * 使用理由を取得する。
     *
     * @return 使用理由
     */
    public String getPurpose() {
        return purpose;
    }

    /**
     * 使用理由を設定する。
     *
     * @param purpose 使用理由
     */
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    /**
     * 金額を取得する。
     *
     * @return 金額
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * 金額を設定する。
     *
     * @param amount 金額
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * 支払日を取得する。
     *
     * @return 支払日
     */
    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    /**
     * 支払日を設定する。
     *
     * @param paymentDate 支払日
     */
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    /**
     * 利用日を取得する。
     *
     * @return 利用日
     */
    public LocalDate getUsageDate() {
        return usageDate;
    }

    /**
     * 利用日を設定する。
     *
     * @param usageDate 利用日
     */
    public void setUsageDate(LocalDate usageDate) {
        this.usageDate = usageDate;
    }
}
