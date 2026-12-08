# Question 1 — References

## AI tools

OpenAI ChatGPT (Codex), December 7, 2026. Used to review the initial payment-processing design, discuss the Strategy pattern and extensibility, implement PaymentProcessor and the payment strategies, update the existing example client, verify behavior with a temporary Java test harness, and prepare this reference documentation. A shareable conversation URL is unavailable to the assistant. The conversation transcript is included in [AI-Conversation.md](AI-Conversation.md). The resulting Java source files in the parent directory contain the AI-assisted implementation.

This reference records the conversation through creation of these files. Subsequent AI assistance must also be documented by appending its transcript or adding a shareable conversation URL.

## Internet resources

- JUnit Platform Console Standalone 1.10.2 (includes JUnit Jupiter 5.10.2), downloaded from Maven Central to compile and execute the nine Part B tests: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar

No Internet articles, tutorials, or code examples were consulted.

## Part B AI assistance and verification

ChatGPT (Codex) implemented the supplied nine-test boilerplate in PaymentProcessorTest.java, retaining the test method names and Javadoc. Payment results use exact String equality; exception tests use assertThrowsExactly, and the unsupported-type test checks the exact required message. Each test is limited to its described scenario. The zero/negative test uses only 0.0 Credit Card and -10.0 PayPal payments.

Verification: compiled with Java 21 and ran with JUnit Jupiter 5.10.2 using Console Standalone 1.10.2. Result: 9 tests found, 9 successful, 0 failed. The AI conversation for this work is appended to AI-Conversation.md.

## Other resources

Howard University, CSCI 363: Large Scale Programming, Fall 2026 Final Exam, December 7, 2026. User-supplied examination guidelines and Question 1 Part A prompt, including the supplied PaymentProcessor.java, PaymentClient.java, required public API, and expected output.

## Scope

AI and Internet assistance are permitted for Questions 1–3 only. Each question requires its own References.md in its designated documentation package. AI conversations require shareable URLs or complete transcripts; Internet resources require direct URLs; other external materials require appropriate references. Missing reference documentation incurs a 10-point penalty per question, deducted cumulatively from the examination score. Reference accuracy and accessibility are the student's responsibility.

No Question 4 work is included in this documentation.

## Payment selection revision

At the user's request, ChatGPT replaced the payment-name if/else chain with a Map<String, PaymentStrategy> lookup, normalizing names with Locale.ROOT. Null and unsupported names retain the required IllegalArgumentException message. Direct custom strategy selection remains available. Java 21 compilation and all nine JUnit Jupiter 5.10.2 tests passed after an approved rerun resolved a sandbox JAR access error. No additional Internet resources were consulted.
