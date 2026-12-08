# AI conversation transcript — Question 1

Date: December 7, 2026. Tool: OpenAI ChatGPT (Codex).

The user-facing conversation through preparation of this documentation is reproduced below. Tool execution details and system/developer instructions are not user-facing conversation and are excluded. The first filesystem inspection was interrupted by the user.

## User

Howard University
Fall 2026 Final Exam
CSCI 363: Large Scale Programming
12/07/2026
Open book and notes. Internet and AI are permitted for Questions 1–3 only. Question 4 must be completed independently without AI or Internet resources. No collaboration.
Total: 100 points
IMPORTANT — External Resources and Academic Integrity
All external resources used in completing the examination must be properly acknowledged. For each question, submit References.md in the designated documentation package containing:
AI tools: Shareable URLs to all AI conversations used, or complete transcripts if shareable URLs are unavailable.
Internet resources: Direct URLs to websites, articles, tutorials, code examples, and other online resources used.
Other resources: Appropriate references to textbooks, publications, or other external materials used.
If no external resources were used, state "No external resources used." Students are responsible for ensuring all references are accurate and accessible. Failure to properly acknowledge external sources constitutes plagiarism.
A 10-point penalty will be assessed for each question that fails to satisfy the reference documentation requirements. Penalties are cumulative and will be deducted from the overall examination score. Documentation of external resources is a mandatory academic integrity requirement.
 use these guidelines for assignment  1-3. DO NOT write anything for question 4 of the final exam. Document this in assignment 1

## Assistant

I’ll find Assignment 1 and add the exam guidelines, including the reference requirements and your instruction to leave Question 4 untouched.

## User

Howard University
Fall 2026 Final Exam
CSCI 363: Large Scale Programming
12/07/2026
Open book and notes. Internet and AI are permitted for Questions 1–3 only. Question 4 must be completed independently without AI or Internet resources. No collaboration.
Total: 100 points
IMPORTANT — External Resources and Academic Integrity
All external resources used in completing the examination must be properly acknowledged. For each question, submit References.md in the designated documentation package containing:
AI tools: Shareable URLs to all AI conversations used, or complete transcripts if shareable URLs are unavailable.
Internet resources: Direct URLs to websites, articles, tutorials, code examples, and other online resources used.
Other resources: Appropriate references to textbooks, publications, or other external materials used.
If no external resources were used, state "No external resources used." Students are responsible for ensuring all references are accurate and accessible. Failure to properly acknowledge external sources constitutes plagiarism.
A 10-point penalty will be assessed for each question that fails to satisfy the reference documentation requirements. Penalties are cumulative and will be deducted from the overall examination score. Documentation of external resources is a mandatory academic integrity requirement.
use these guidelines for questions 1-3 of the final exam. DO NOT write anything for question 4 of the final exam

## Assistant

I’ll follow these guidelines for Questions 1–3, including documenting all external resources in each question’s `References.md`. AI use must include a shareable conversation URL or a complete transcript.

I will not write, edit, or assist with Question 4.

## User

Given Code — PaymentProcessor.java
```java
package org.howard.edu.lsp.finalexam.question1;
 
public class PaymentProcessor {
    public String processPayment(String paymentType, double amount) {
        if (paymentType.equalsIgnoreCase("CREDIT")) {
            return "Credit Card payment: $" + amount;
        } else if (paymentType.equalsIgnoreCase("PAYPAL")) {
            return "PayPal payment: $" + amount;
        } else if (paymentType.equalsIgnoreCase("BANK")) {
            return "Bank Transfer payment: $" + amount;
        } else {
            throw new IllegalArgumentException("Unsupported payment type");
        }
    }
}
```
Existing Client Code — PaymentClient.java
```java
package org.howard.edu.lsp.finalexam.question1;
 
public class PaymentClient {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        System.out.println(processor.processPayment("CREDIT", 100.0));
        System.out.println(processor.processPayment("PAYPAL", 50.5));
        System.out.println(processor.processPayment("BANK", 250.0));
    }
}
```
Expected Output
```text
Credit Card payment: $100.0
PayPal payment: $50.5
Bank Transfer payment: $250.0
```

 Part A — Object-Oriented Refactoring (20 Points)
Refactor the supplied implementation using an appropriate design pattern discussed in class. Your refactored implementation must satisfy the following requirements:
1. Continue supporting Credit Card, PayPal, and Bank Transfer payments.
2. Encapsulate each payment-processing behavior independently.
3. Allow the client to select and change payment-processing behavior at runtime without creating a new PaymentProcessor instance.
4. Allow additional payment-processing behaviors to be introduced without modifying the existing payment-processing behaviors or the processPayment() method.
5. Eliminate payment-type conditional logic from the processPayment() method.
6. Preserve the original payment messages exactly, including capitalization, spacing, and numeric formatting.
7. Preserve the original behavior for zero and negative payment amounts. Do not introduce additional amount validation.

Required Public API
Your refactored PaymentProcessor class must provide the following public constructor and methods with the exact signatures shown:
```java
public PaymentProcessor();
public void setPaymentType(String paymentType);
public String processPayment(double amount);
```
The setPaymentType() method must support the case-insensitive names "CREDIT", "PAYPAL", and "BANK". If an unsupported payment type is supplied, throw an IllegalArgumentException with the message "Unsupported payment type". If processPayment() is called before a payment type has been selected, throw an IllegalStateException.
You may introduce additional classes, interfaces, constructors, and methods as necessary. You are responsible for determining the appropriate internal design and relationships.

Example Client Usage After Refactoring
```java
PaymentProcessor processor = new PaymentProcessor();
processor.setPaymentType("CREDIT");
System.out.println(processor.processPayment(100.0));
processor.setPaymentType("PAYPAL");
System.out.println(processor.processPayment(50.5));
processor.setPaymentType("BANK");
System.out.println(processor.processPayment(250.0));
```
The expected output is unchanged. Notice that the same PaymentProcessor instance is used for all three payments. The client code is provided for illustration only. You are not required to submit a client or driver program.
My initital plan was to have a class with fields for paymentType, and amount. The constructor would then create an object with these values, process payment would print these values. Is this a good initital plan, or is there anything I missed

## Assistant

Your plan captures the payment data, but it misses the main goal: **encapsulating each payment behavior independently and switching behaviors on the same processor**.

A few adjustments:

- The required constructor takes no arguments: `PaymentProcessor()`.
- Pass `amount` to `processPayment(double amount)` each time; it doesn’t need to be a field.
- `processPayment()` must **return a String**, rather than print it.
- A `paymentType` string field alone would likely lead back to conditionals inside `processPayment()`, which the requirements prohibit.

The **Strategy pattern** fits these requirements:

- Create a `PaymentStrategy` interface with a method such as `String processPayment(double amount)`.
- Implement separate Credit Card, PayPal, and Bank Transfer strategy classes.
- Have `PaymentProcessor` store a reference to the currently selected strategy.
- Let `setPaymentType(String)` select that strategy, handling names case-insensitively.
- Have `processPayment(double)` delegate to the selected strategy, throwing `IllegalStateException` when none is selected.

Each strategy returns its exact original message using ordinary string concatenation with `amount`. That preserves numeric formatting and allows zero and negative amounts.

For extensibility, you could also provide a method that accepts a `PaymentStrategy` directly. New behaviors could then be added and selected without changing `processPayment()` or the existing strategies.

Remember to include this conversation’s shareable URL—or its complete transcript—in Question 1’s `References.md`.

## User

make a reference and put these automatically. As for the plan, the interface works but be mindful that additional behaviors can be harder

## Assistant

I’ll locate Question 1’s documentation and add a `References.md` with the conversation transcript. For the design, allowing clients to supply a strategy directly would make adding behaviors easier without changing the payment-name selection logic.

## Assistant

Created Question 1’s [References.md](References.md) and saved the conversation in [AI-Conversation.md](AI-Conversation.md). I’ll update these as we continue.

Agreed on extensibility: a `setPaymentStrategy(PaymentStrategy strategy)` method would let clients supply new behaviors without modifying the processor. The required `setPaymentType(String)` can remain for the three built-in names.

## User

code the plan now

## Assistant

I’ll implement the Strategy pattern with runtime switching and direct strategy selection, then verify the required behavior and update the references.

## Assistant

Implemented the Strategy pattern with separate payment classes and `setPaymentStrategy(...)` for additional behaviors. Updated the existing client and references.

Compilation and checks passed for exact output, runtime switching, case-insensitive names, zero and negative amounts, required exceptions, and custom strategies.

## User

Part B — JUnit 5 Testing (5 Points)
Complete the following JUnit 5 test class. The test method names and Javadoc comments describe the required behavior. You are responsible for implementing the test logic and appropriate JUnit assertions.
PaymentProcessorTest.java
```java
package org.howard.edu.lsp.finalexam.question1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentProcessorTest {
    private PaymentProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PaymentProcessor();
    }

    /**
     * Verifies that a Credit Card payment of $100.0
     * returns the expected payment message.
     */
    @Test
    void testCreditCardPayment() {
        // TODO: Implement test
    }

    /**
     * Verifies that a PayPal payment of $50.5
     * returns the expected payment message.
     */
    @Test
    void testPayPalPayment() {
        // TODO: Implement test
    }

    /**
     * Verifies that a Bank Transfer payment of $250.0
     * returns the expected payment message.
     */
    @Test
    void testBankTransferPayment() {
        // TODO: Implement test
    }

    /**
     * Verifies that the same PaymentProcessor instance
     * can switch from Credit Card to PayPal and then
     * to Bank Transfer at runtime.
     * Process a payment of $100.0 using each payment
     * type and verify all three results.
     */
    @Test
    void testSwitchingPaymentTypes() {
        // TODO: Implement test
    }

    /**
     * Verifies that a previously selected payment type
     * can be selected again. Using the same instance,
     * process a $200.0 Credit Card payment, switch to PayPal,
     * process another $200.0 payment, then switch back to
     * Credit Card and process a third payment. Verify all three results.
     */
    @Test
    void testSwitchBackToOriginalPaymentType() {
        // TODO: Implement test
    }

    /**
     * Verifies that the original behavior is preserved
     * for zero and negative payment amounts.
     * Process a $0.0 Credit Card payment and a
     * $-10.0 PayPal payment. Verify both results.
     */
    @Test
    void testZeroAndNegativeAmounts() {
        // TODO: Implement test
    }

    /**
     * Verifies that payment type names are case-insensitive.
     * Select "credit" and process a $100.0 payment.
     * Verify the expected Credit Card payment message.
     */
    @Test
    void testCaseInsensitivePaymentType() {
        // TODO: Implement test
    }

    /**
     * Verifies that selecting an unsupported payment
     * type throws IllegalArgumentException with the
     * required exception message.
     */
    @Test
    void testUnsupportedPaymentType() {
        // TODO: Implement test
    }

    /**
     * Verifies that attempting to process a payment
     * before selecting a payment type throws IllegalStateException.
     */
    @Test
    void testPaymentWithoutSelectingType() {
        // TODO: Implement test
    }
}
```

write and verify the junit codes based on the boilerplate. For guidelines, assert the EXACT output desired. Any variations should cause the test to fail. Each test should serve a specific fail/succeess condition (for example test zero and negative should not test for positive numbers

[Transcription note: The supplied boilerplate above is reconstructed from the unchanged method names, Javadoc, setup, and imports, with each test body restored to its TODO. Whitespace is normalized; the original included the page label "PaymentProcessorTest.java (continued)" before the switch-back test.]

## Assistant

I’ll implement all nine tests with exact string assertions, keep each test focused on its documented behavior, and run them with JUnit 5.

## Tool approval request

May I download the JUnit 5 runner from Maven Central and run the nine tests? The sandbox blocked the download.

## Assistant

All nine tests passed with JUnit Jupiter 5.10.2. The string assertions check capitalization, spacing, and numeric formatting exactly. The zero/negative test uses only the two specified amounts. I’m recording the test work and runner download in the references.

## Assistant

Implemented [PaymentProcessorTest.java](../PaymentProcessorTest.java) with all nine required tests and preserved the method names and Javadoc.

- Exact string assertions reject formatting differences.
- Each test follows its specified scenario.
- Exact exception types and the required unsupported-type message are checked.

Verified with JUnit 5.10.2: **9 passed, 0 failed**. Updated the references and conversation transcript.

## Follow-up discussion — User

the main advantages for the strategy pattern is 1 is better scalability, however we still use the if else

## Assistant

Yes—the `if/else` remains in `setPaymentType()`, where it selects a built-in strategy. The Strategy pattern separates that **selection** from the **payment behavior**.

`processPayment()` simply delegates to the selected strategy. Each behavior lives in its own class, and the same processor can switch behaviors at runtime.

Your scalability concern is valid: adding another named option to `setPaymentType()` would require changing that method. Our additional `setPaymentStrategy()` method avoids that limitation: clients can supply a new strategy without modifying `PaymentProcessor` or existing strategies.

## User

so the code uses the if else loop still?

## Assistant

Yes. The code still uses an **`if/else` conditional**, not a loop, in `setPaymentType()` to select a strategy.

There is **no payment-type conditional in `processPayment()`**, which satisfies the requirement. New behaviors can use `setPaymentStrategy()` without adding another `if/else` branch.

## User

so how does the client use our new features

## Assistant

The client can select built-in payments by name and switch them on the same processor:

```java
PaymentProcessor processor = new PaymentProcessor();

processor.setPaymentType("CREDIT");
System.out.println(processor.processPayment(100.0));

processor.setPaymentType("PAYPAL");
System.out.println(processor.processPayment(50.5));
```

For a new payment type, create a strategy:

```java
public class CashPayment implements PaymentStrategy {
    @Override
    public String processPayment(double amount) {
        return "Cash payment: $" + amount;
    }
}
```

Then select it directly:

```java
processor.setPaymentStrategy(new CashPayment());
System.out.println(processor.processPayment(25.0));
```

This adds Cash payments without changing `PaymentProcessor`, its `if/else`, or existing payment classes.

## User

so why is the if else still used

## Assistant

The `if/else` translates the required strings—`"CREDIT"`, `"PAYPAL"`, and `"BANK"`—into strategy objects. It also rejects unsupported names.

Strategy separates payment behaviors; it doesn’t eliminate the need to select one. Our `setPaymentStrategy()` lets clients supply a strategy directly, bypassing that `if/else`.

We could replace the conditional with a lookup map, but the assignment only requires removing payment-type conditionals from `processPayment()`.

## User

so why is the old code used

## Assistant

We retained the original **name-selection logic** because the required `setPaymentType(String)` API must recognize `"CREDIT"`, `"PAYPAL"`, and `"BANK"`.

What changed is what those branches do:

- **Before:** each branch performed the payment behavior.
- **Now:** each branch selects a separate strategy object; `processPayment()` delegates to it.

The repeated `if/else` isn’t essential—we could use a map instead. Keeping it was a simple implementation choice, not a Strategy pattern requirement.

## User

if we can modify the code for the base files, we shouldnt use an if else loop

## Assistant

I’ll replace the payment-name `if/else` chain with a strategy lookup map, keep the required API, and rerun the payment tests.

## Tool approval request

May I rerun compilation and payment tests outside the sandbox to resolve Java's access-denied error on the existing JUnit JAR?

## User

so what changed

## Assistant

`setPaymentType()` now looks up the name in a map instead of using an `if/else` chain. It still accepts case-insensitive names and throws the same exception for unsupported types. The remaining `if` statements check for invalid input or a missing strategy. All nine tests passed.

## Assistant

Changed `setPaymentType()` from an `if/else` chain to a map lookup:

```java
PaymentStrategy strategy =
        PAYMENT_STRATEGIES.get(paymentType.toUpperCase(Locale.ROOT));
```

The map connects `CREDIT`, `PAYPAL`, and `BANK` to their strategy objects. Remaining `if` checks only handle invalid input or an unselected strategy.

The required API and output are unchanged. **All nine JUnit tests passed.**
