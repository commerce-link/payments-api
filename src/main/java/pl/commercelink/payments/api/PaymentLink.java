package pl.commercelink.payments.api;

import java.util.Map;

public record PaymentLink(String url, String method, Map<String, String> params, PaymentSource paymentSource) {

    public PaymentLink {
        if (paymentSource == null) {
            paymentSource = PaymentSource.OnlinePayment;
        }
    }

    public PaymentLink(String url, String method, Map<String, String> params) {
        this(url, method, params, PaymentSource.OnlinePayment);
    }
}
