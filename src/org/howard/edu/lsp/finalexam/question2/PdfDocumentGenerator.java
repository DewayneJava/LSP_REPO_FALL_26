package org.howard.edu.lsp.finalexam.question2;

public class PdfDocumentGenerator extends DocumentGenerator {
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}
