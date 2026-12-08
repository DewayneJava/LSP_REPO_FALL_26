package org.howard.edu.lsp.finalexam.question2;

public class TextDocumentGenerator extends DocumentGenerator {
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
