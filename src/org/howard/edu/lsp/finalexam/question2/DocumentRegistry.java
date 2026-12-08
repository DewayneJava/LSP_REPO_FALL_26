package org.howard.edu.lsp.finalexam.question2;

/** The single application-wide registry of successful generations. */
public final class DocumentRegistry {
    private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    private int documentCount;

    private DocumentRegistry() {
    }

    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    public synchronized void recordDocument() {
        documentCount++;
    }

    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
