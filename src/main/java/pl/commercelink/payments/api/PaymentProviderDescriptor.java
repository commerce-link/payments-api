package pl.commercelink.payments.api;

import pl.commercelink.provider.api.ProviderDescriptor;

public interface PaymentProviderDescriptor extends ProviderDescriptor<PaymentProvider> {

    default PaymentSource paymentSource() {
        return PaymentSource.OnlinePayment;
    }
}
