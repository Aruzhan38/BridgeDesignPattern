package DocumentFormats.Documents;

import DocumentFormats.Formats.*;

public class Main {
    public static void main(String[] args) {
        Document reportPdf = new Report(new PdfFormat());
        reportPdf.export();

        Document resumeDocs = new Resume(new DocxFormat());
        resumeDocs.export();

        Document reportHtml = new Report(new HtmlFormat());
        reportHtml.export();
    }
}