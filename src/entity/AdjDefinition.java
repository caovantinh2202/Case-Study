package entity;

public class AdjDefinition extends MeaningDef {
    @Override
    public String getFormattedString() {
        return formatMeaning("Tính từ");
    }

    @Override
    public String toFileString() {
        return formatFileString("ADJ");
    }
}