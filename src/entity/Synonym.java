package entity;

import java.util.List;
import java.util.Scanner;

public class Synonym extends Definition {
    public Synonym() {
    }

    public Synonym(String content) {
        this.content = content;
    }

    @Override
    public String getFormattedString() {
        return "- " + content;
    }

    @Override
    public void askUserToFillData(Scanner scanner, List<String> params) {
    }

    @Override
    public String toFileString() {
        return "SYN|" + content;
    }
}