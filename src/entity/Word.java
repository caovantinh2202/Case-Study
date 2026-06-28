package entity;

import java.util.LinkedList;

public class Word {
    private String keyword;
    private final LinkedList<Definition> definitions = new LinkedList<>();

    public Word() {}
    public Word(String keyword) { this.keyword = keyword; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public LinkedList<Definition> getDefinitions() { return definitions; }
    public void addDefinition(Definition def) { this.definitions.add(def); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String pronoun = "";
        LinkedList<Definition> others = new LinkedList<>();
        LinkedList<Synonym> syns = new LinkedList<>();

        for (Definition d : definitions) {
            if (d instanceof Pronunciation) pronoun = d.getFormattedString();
            else if (d instanceof Synonym) syns.add((Synonym) d);
            else others.add(d);
        }

        sb.append("@").append(keyword).append(pronoun).append("\n");
        for (Definition d : others) {
            sb.append(d.getFormattedString()).append("\n");
        }
        if (!syns.isEmpty()) {
            sb.append("* Tương đồng\n");
            for (Synonym s : syns) {
                sb.append(s.getFormattedString()).append("\n");
            }
        }
        return sb.toString().trim();
    }
}