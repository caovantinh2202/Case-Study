package entity;

import java.util.List;
import java.util.Scanner;

public abstract class MeaningDef extends Definition {
    protected String sentence;
    protected String sentenceMeaning;

    public String getSentence() { return sentence; }
    public void setSentence(String sentence) { this.sentence = sentence; }

    public String getSentenceMeaning() { return sentenceMeaning; }
    public void setSentenceMeaning(String sentenceMeaning) { this.sentenceMeaning = sentenceMeaning; }

    @Override
    public void askUserToFillData(Scanner scanner, List<String> params) {
        System.out.print("Sentence: ");
        String s = scanner.nextLine().trim();
        if (!s.isEmpty()) {
            this.sentence = s;
            params.add(s);
            System.out.print("Sentence's meaning: ");
            String sm = scanner.nextLine().trim();
            this.sentenceMeaning = sm;
            params.add(sm);
        }
    }

    protected String formatMeaning(String typeHeader) {
        StringBuilder sb = new StringBuilder();
        sb.append("* ").append(typeHeader).append("\n");
        sb.append("- ").append(content);
        if (sentence != null && !sentence.isEmpty()) {
            sb.append("\n= ").append(sentence);
            if (sentenceMeaning != null && !sentenceMeaning.isEmpty()) {
                sb.append("+ ").append(sentenceMeaning);
            }
        }
        return sb.toString();
    }

    protected String formatFileString(String tag) {
        return tag + "|" + (content != null ? content : "") + "|"
                + (sentence != null ? sentence : "") + "|"
                + (sentenceMeaning != null ? sentenceMeaning : "");
    }
}