package service;

import entity.*;
import java.io.*;
import java.util.*;

public class Dictionary {
    private static Dictionary instance;
    private final Map<String, Word> wordMap = new HashMap<>();
    private final LinkedList<Word> wordList = new LinkedList<>();
    private final String DB_DIR = "database";

    private Dictionary() {
        File dir = new File(DB_DIR);
        if (!dir.exists()) dir.mkdirs();
        loadAllFromDisk();
    }

    public static synchronized Dictionary instance() {
        if (instance == null) instance = new Dictionary();
        return instance;
    }

    public Word lookup(String keyword) {
        return wordMap.get(keyword.toLowerCase());
    }

    public void define(String keyword, Definition def) {
        String kw = keyword.toLowerCase();
        Word word = wordMap.get(kw);
        if (word == null) {
            word = new Word(kw);
            wordMap.put(kw, word);
            insertAlphabetically(word);
            System.out.println("@" + kw + " is not existed in database, created new one!");
        }
        word.addDefinition(def);
        saveToDisk(word);
        System.out.println("Saved!");
    }

    public void drop(String keyword) {
        String kw = keyword.toLowerCase();
        Word w = wordMap.remove(kw);
        if (w != null) {
            wordList.remove(w);
            File f = new File(DB_DIR + File.separator + kw + ".def");
            if (f.exists()) f.delete();
            System.out.println("@" + kw + " dropped!");
        } else {
            System.out.println("Word not found.");
        }
    }

    public void export(String filePath) {
        System.out.print("Exporting ");
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            int total = wordList.size();
            int count = 0;
            for (Word w : wordList) {
                pw.println(w.toString());
                pw.println();
                count++;
                if (total > 0 && count % Math.max(1, total / 10) == 0) {
                    System.out.print((int)((count * 100.0f) / total) + "%..");
                }
            }
            System.out.println("Done!");
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }

    private void insertAlphabetically(Word newWord) {
        ListIterator<Word> it = wordList.listIterator();
        while (it.hasNext()) {
            Word cur = it.next();
            if (newWord.getKeyword().compareToIgnoreCase(cur.getKeyword()) < 0) {
                it.previous();
                it.add(newWord);
                return;
            }
        }
        wordList.addLast(newWord);
    }

    private void saveToDisk(Word word) {
        File f = new File(DB_DIR + File.separator + word.getKeyword() + ".def");
        try (PrintWriter pw = new PrintWriter(new FileWriter(f))) {
            pw.println("KEYWORD|" + word.getKeyword());
            for (Definition d : word.getDefinitions()) {
                pw.println(d.toFileString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadAllFromDisk() {
        File dir = new File(DB_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".def"));
        if (files == null) return;

        for (File f : files) {
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                Word word = null;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split("\\|", -1);
                    if (parts[0].equals("KEYWORD")) {
                        word = new Word(parts[1]);
                        wordMap.put(parts[1], word);
                        insertAlphabetically(word);
                    } else if (word != null) {
                        Definition def = parseDefFromFile(parts);
                        if (def != null) word.addDefinition(def);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private Definition parseDefFromFile(String[] p) {
        String tag = p[0];
        String content = p.length > 1 ? p[1] : "";
        switch (tag) {
            case "PRONOUN": return new Pronunciation(content);
            case "SYN": return new Synonym(content);
            case "NOUN": case "ADJ": case "VERB":
                String flag = tag.equals("NOUN") ? "-n" : tag.equals("ADJ") ? "-a" : "-v";
                Definition def = Factory.create(flag);
                if (def != null) {
                    def.setContent(content);
                    if (def instanceof MeaningDef && p.length >= 4) {
                        ((MeaningDef) def).setSentence(p[2]);
                        ((MeaningDef) def).setSentenceMeaning(p[3]);
                    }
                }
                return def;
            default: return null;
        }
    }

    LinkedList<Word> getWordList() { return wordList; }
}