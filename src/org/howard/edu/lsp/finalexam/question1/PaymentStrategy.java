package org.howard.edu.lsp.finalexam.question1;

/** A payment-processing behavior that can be selected at runtime. */
public interface PaymentStrategy {
    String processPayment(double amount);
}
