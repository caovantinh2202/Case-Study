package entity;

public class NounDefinition extends MeaningDef {
    @Override
    public String getFormattedString() {
        return formatMeaning("Danh từ");
    }

    @Override
    public String toFileString() {
        return formatFileString("NOUN");
    }
}