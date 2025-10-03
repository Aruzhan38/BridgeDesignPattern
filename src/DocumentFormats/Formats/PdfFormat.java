package DocumentFormats.Formats;

public class PdfFormat implements Format {
    public void export(String title,String content) {
        System.out.println("Exporting to Pdf:" +"\n" + title +"\n" + content );
    }
}
