package DocumentFormats.Formats;

public class HtmlFormat implements Format {
    public void export(String title,String content) {
        System.out.println("Exporting to Html"+ "\n" +"<html><h1>" + title + "</h1><p>"+ content + "</p></html>" );
    }
}
