package DocumentFormats.Documents;

import DocumentFormats.Formats.Format;

public class Resume extends Document {
    public Resume(Format format) {
        super(format);
    }

    @Override
    void export() {
        format.export("Resume", "This is a resume. Name: Aruzhan Toktarbekova\n" +
                "Job Experience: 2 years in Software Engineering.");
    }
}