package entity;

import java.util.List;
import java.util.Scanner;

public class Pronunciation extends Definition {
    public Pronunciation() {
    }

    public Pronunciation(String content) {
        this.content = content;
    }

    @Override
    public String getFormattedString() {
        return " " + content;
    }

    @Override
    public void askUserToFillData(Scanner scanner, List<String> params) {
    }

    @Override
    public String toFileString() {
        return "PRONOUN|" + content;
    }
}