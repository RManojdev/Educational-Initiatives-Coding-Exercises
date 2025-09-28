// Product interface
interface Document {
    void open();
}

// Concrete Product A
class WordDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening a Word document.");
    }
}

// Concrete Product B
class PdfDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening a PDF document.");
    }
}

// Creator abstract class with the factory method
abstract class DocumentCreator {
    public void createAndOpenDocument() {
        Document document = createDocument();
        document.open();
    }

    // The factory method
    public abstract Document createDocument();
}

// Concrete Creator A
class WordDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}

// Concrete Creator B
class PdfDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new PdfDocument();
    }
}

// Main class to demonstrate the pattern
public class FactoryMethodPattern {
    public static void main(String[] args) {
        // Create and open a Word document
        DocumentCreator wordCreator = new WordDocumentCreator();
        wordCreator.createAndOpenDocument();

        // Create and open a PDF document
        DocumentCreator pdfCreator = new PdfDocumentCreator();
        pdfCreator.createAndOpenDocument();
    }
}