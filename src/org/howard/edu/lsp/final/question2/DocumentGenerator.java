package org.howard.edu.lsp.finalexam.question2;

/** Uses a factory method to create documents and records successful generation. */
public abstract class DocumentGenerator {
    private final DocumentRegistry registry = DocumentRegistry.getInstance();

    protected abstract Document createDocument();

    public final String generate() {
        Document document = createDocument();
        String result = document.generate();
        registry.recordDocument();
        return result;
    }

    public final int getDocumentCount() {
        return registry.getDocumentCount();
    }
}
