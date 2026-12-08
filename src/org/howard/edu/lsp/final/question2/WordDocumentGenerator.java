package org.howard.edu.lsp.finalexam.question2;

public class WordDocumentGenerator extends DocumentGenerator {
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
