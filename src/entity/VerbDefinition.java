package entity;

public class VerbDefinition extends MeaningDef {
    @Override
    public String getFormattedString() {
        return formatMeaning("Động từ");
    }

    @Override
    public String toFileString() {
        return formatFileString("VERB");
    }
}