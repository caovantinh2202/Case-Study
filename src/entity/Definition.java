package entity;

import java.util.List;
import java.util.Scanner;

public abstract class Definition {
    protected String content;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public abstract String getFormattedString();

    public abstract void askUserToFillData(Scanner scanner, List<String> params);

    public abstract String toFileString();
}