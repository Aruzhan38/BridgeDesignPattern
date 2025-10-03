package DocumentFormats.Documents;

import DocumentFormats.Formats.Format;

public class Report extends Document {
    public Report(Format format) {
        super(format);
    }
    
    @Override
    void export() {
        format.export("Report", "This is a report about company performance.");
    }
}
