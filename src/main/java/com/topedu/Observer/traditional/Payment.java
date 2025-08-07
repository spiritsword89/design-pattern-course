package com.topedu.Observer.traditional;

public class Payment {
    private Integer id;
    private Integer userId;
    private Integer productId;
    private String invoiceSerialNumber;
    private Float amount;

    public Payment(Integer id, Integer userId, Integer productId, String invoiceSerialNumber, Float amount) {
        this.id = id;
        this.userId = userId;
        this.productId = productId;
        this.invoiceSerialNumber = invoiceSerialNumber;
        this.amount = amount;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getInvoiceSerialNumber() {
        return invoiceSerialNumber;
    }

    public void setInvoiceSerialNumber(String invoiceSerialNumber) {
        this.invoiceSerialNumber = invoiceSerialNumber;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", userId=" + userId +
                ", productId=" + productId +
                ", invoiceSerialNumber='" + invoiceSerialNumber + '\'' +
                ", amount=" + amount +
                '}';
    }
}
