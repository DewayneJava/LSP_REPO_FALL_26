# Question 2 AI conversation transcript

OpenAI ChatGPT (Codex), December 7, 2026. Earlier conversation context is preserved in ../../question1/doc/AI-Conversation.md. This file records the Question 2 user-facing exchange; internal instructions and tool execution details are excluded.

## User

Question 2 — Object-Oriented Design and Refactoring (35 Points)
An application generates PDF, Word, and Text documents and must maintain an application-wide count of generated documents. The existing implementation uses conditional logic and maintains a separate registry for each generator. Refactor the application using appropriate design patterns discussed in class. No actual files need to be produced; document generation is represented by a string.
Given Code — DocumentRegistry.java
```java
package org.howard.edu.lsp.finalexam.question2;
public class DocumentRegistry {
    private int documentCount = 0;
    public void recordDocument() { documentCount++; }
    public int getDocumentCount() { return documentCount; }
}
```
DocumentGenerator.java
```java
package org.howard.edu.lsp.finalexam.question2;
public class DocumentGenerator {
    private DocumentRegistry registry = new DocumentRegistry();
    public String generate(String type) {
        String result;
        if (type.equalsIgnoreCase("PDF")) {
            result = "Generating PDF document";
        } else if (type.equalsIgnoreCase("WORD")) {
            result = "Generating Word document";
        } else if (type.equalsIgnoreCase("TEXT")) {
            result = "Generating Text document";
        } else {
            throw new IllegalArgumentException("Unsupported document type");
        }
        registry.recordDocument();
        return result;
    }
    public int getDocumentCount() { return registry.getDocumentCount(); }
}
```
Existing Client Code
```java
DocumentGenerator generator1 = new DocumentGenerator();
DocumentGenerator generator2 = new DocumentGenerator();
System.out.println(generator1.generate("PDF"));
System.out.println(generator2.generate("WORD"));
System.out.println(generator1.generate("TEXT"));
System.out.println("Generator 1 count: " + generator1.getDocumentCount());
System.out.println("Generator 2 count: " + generator2.getDocumentCount());
```
Current Output
```text
Generating PDF document
Generating Word document
Generating Text document
Generator 1 count: 2
Generator 2 count: 1
```

 Part A — Object-Oriented Refactoring (20 Points)
Document Creation
• Support PDF, Word, and Text documents and preserve the original generation messages exactly.
• Separate the responsibility for creating document objects from the code that uses them.
• Allow new document types to be introduced by adding classes without modifying existing document creator implementations.
• Eliminate document-type conditional logic from the generation functionality.
• Use appropriate object-oriented abstractions, inheritance, and polymorphism.
Shared Document Registry
• Only one DocumentRegistry instance may exist in the application.
• Every document generator must use the same DocumentRegistry instance, regardless of the number of generators.
• Application code must not be able to directly create additional registry instances.
• Each successful document generation increments the count exactly once. Unsuccessful generation does not increment the count.
• All generators must report the same application-wide count.
You may modify the supplied classes and client code and introduce additional classes and interfaces. Preserve existing functionality except for the corrected count. More than one design pattern may be necessary. No client or driver submission is required.
Expected Output After Refactoring
```text
Generating PDF document
Generating Word document
Generating Text document
Generator 1 count: 3
Generator 2 count: 3
```
The client implementation may differ after refactoring.
implement a singleton pattern where generator 1 and 2 track seperate document counts. This would make getting the counts very trial

## Assistant

The Singleton registry fits, but Question 2 requires a shared count: after those three generations, both generators must report `3`. I’ll implement that requirement and use Factory Method to separate document creation from generation, so new types can be added through new classes.

## Assistant

Implemented **Singleton** for the shared registry and **Factory Method** for document creation.

All generators report the same application-wide count, as required. New document types can be added with new document and generator classes.

Verified exact messages, shared counts, one increment per success, and no increment on failure. Added Question 2 references and the conversation transcript.

## User

Part B — JUnit 5 Testing (5 Points)
Complete the following JUnit 5 test class. Do not change the supplied test method names or assertions. Replace placeholders with actual test logic. You may add assertions. Do not hardcode results. All five tests must pass. Account for shared registry state between tests.

 DocumentGeneratorTest.java
```java
package org.howard.edu.lsp.finalexam.question2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class DocumentGeneratorTest {
    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        // TODO
        String result = null;
        assertEquals("Generating PDF document", result);
    }
    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        // TODO
        String result = null;
        assertEquals("Generating Word document", result);
    }
    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        // TODO
        String result = null;
        assertEquals("Generating Text document", result);
    }
    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        // TODO
        DocumentRegistry registry1 = null;
        DocumentRegistry registry2 = null;
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }
    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        // TODO
        int initialCount = 0;
        int finalCount = 0;
        assertEquals(3, finalCount - initialCount);
    }
}
```

## Assistant

I’ll implement the five tests, preserve the supplied assertions, and measure the count increase from the registry’s current value so the test handles shared state.

## Tool approval request

May I rerun compilation and the five JUnit tests outside the sandbox? Java reported access denied while closing the existing JUnit runner JAR.

## Assistant

Implemented DocumentGeneratorTest.java, preserving all five method names and supplied assertions.

The count test uses the actual starting count and verifies every generator reports the shared final count.

**All 5 tests passed**, including randomized order with a nonzero starting count. Updated references and transcript.
