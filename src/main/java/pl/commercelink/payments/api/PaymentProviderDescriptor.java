package pl.commercelink.payments.api;

import pl.commercelink.provider.api.ProviderDescriptor;

public interface PaymentProviderDescriptor extends ProviderDescriptor<PaymentProvider> {

    default PaymentMethod paymentMethod() {
        return PaymentMethod.ONLINE_PAYMENT;
    }
}
