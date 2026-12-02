package pl.commercelink.payments.api;

public record PaymentWebhookResult(String orderId, String reference, double fee, boolean processable,
                                   PaymentSource paymentSource) {

    public PaymentWebhookResult {
        if (paymentSource == null) {
            paymentSource = PaymentSource.OnlinePayment;
        }
    }

    public PaymentWebhookResult(String orderId, String reference, double fee, boolean processable) {
        this(orderId, reference, fee, processable, PaymentSource.OnlinePayment);
    }
}
