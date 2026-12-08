package org.howard.edu.lsp.finalexam.question1;

import java.util.Locale;
import java.util.Map;

public class PaymentProcessor {
    private static final Map<String, PaymentStrategy> PAYMENT_STRATEGIES = Map.of(
            "CREDIT", new CreditCardPayment(),
            "PAYPAL", new PayPalPayment(),
            "BANK", new BankTransferPayment());

    private PaymentStrategy paymentStrategy;

    public PaymentProcessor() {
    }

    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        PaymentStrategy strategy = PAYMENT_STRATEGIES.get(paymentType.toUpperCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        setPaymentStrategy(strategy);
    }

    /** Selects a behavior, including a client-defined payment strategy. */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = java.util.Objects.requireNonNull(paymentStrategy);
    }

    public String processPayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment type has not been selected");
        }
        return paymentStrategy.processPayment(amount);
    }
}
