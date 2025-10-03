package DocumentFormats.Formats;

public class DocxFormat implements Format {
    public void export(String title,String content) {
        System.out.println("Exporting to Docx:"+ "\n" + title +"\n" + content );
    }
}
