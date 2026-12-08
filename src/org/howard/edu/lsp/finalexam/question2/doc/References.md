# Question 2 — References

## AI tools

OpenAI ChatGPT (Codex), December 7, 2026. Used to implement and verify the Singleton registry and Factory Method document generators. A shareable URL is unavailable to the assistant. The Question 2 exchange is reproduced in [AI-Conversation.md](AI-Conversation.md). The earlier examination instructions and conversation context are recorded in [the preceding transcript](../../question1/doc/AI-Conversation.md); retain both transcripts with the submission if no shareable URL is provided.

The AI-assisted source files are in the parent question2 directory. The implementation uses one private-constructor registry, an abstract DocumentGenerator creator, concrete creator subclasses, and a Document interface with three concrete document classes. The generator records a document only after generation returns successfully. Clients select a concrete generator rather than passing a type string.

## Internet resources

JUnit Platform Console Standalone 1.10.2 (JUnit Jupiter 5.10.2), previously downloaded for Question 1 and reused locally to run Question 2 tests: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar

No Internet articles, tutorials, or code examples were consulted for Question 2.

## Part B

ChatGPT (Codex) completed DocumentGeneratorTest.java using the supplied five test method names, Javadoc, and assertions. Results are obtained from actual generator calls. The count test reads the current registry count before and after three generations and checks all generators against the final shared count. No registry reset or zero initial count is assumed.

All five tests passed with JUnit Jupiter 5.10.2 in default order and randomized order (seeds 42 and 7). Seed 7 places the count test last, after three prior document generations, verifying a nonzero starting count. A sandbox-related JAR access error during the first compilation was resolved by an approved rerun outside the sandbox; that compilation and both subsequent runs completed successfully.

## Other resources

Howard University, CSCI 363: Large Scale Programming, Fall 2026 Final Exam, December 7, 2026, Question 2 Part A and supplied code, as provided by the user.

## Verification

Compiled all Question 2 Java sources with Java 21 and ran a temporary verification program. Checks passed for exact PDF/Word/Text strings, one shared registry, private registry construction, count increments of exactly one, unchanged counts after creation and generation exceptions, and introduction of another document behavior without editing existing creators. After three successful generations, every generator reported 3.
