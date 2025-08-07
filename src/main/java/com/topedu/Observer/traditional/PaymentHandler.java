package com.topedu.Observer.traditional;

public class PaymentHandler {

    private PaymentService paymentService;
    private PurchaseService purchaseService;
    private UserService userService;

    public PaymentHandler(PaymentService paymentService, PurchaseService purchaseService, UserService userService) {
        this.paymentService = paymentService;
        this.purchaseService = purchaseService;
        this.userService = userService;
    }

    public void onPaymentSuccess(Payment payment) {
        paymentService.update(payment);
        purchaseService.update(payment);
        userService.update(payment);
    }
}
