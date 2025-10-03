package DocumentFormats.Documents;

import DocumentFormats.Formats.Format;

public abstract class Document {
    protected Format format;

    Document(Format format) {
        this.format = format;
    }

    abstract void export();
}
