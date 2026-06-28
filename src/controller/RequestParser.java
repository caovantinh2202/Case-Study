package controller;

import entity.Definition;
import entity.Factory;
import model.Request;
import java.util.Scanner;

public class RequestParser {
    private final Scanner scanner = new Scanner(System.in);

    public Request parse(String rawInput) {
        if (rawInput == null || rawInput.trim().isEmpty()) return null;
        String[] tokens = rawInput.trim().split("\\s+");
        String action = tokens[0].toLowerCase();

        Request req = new Request();
        req.setAction(action);

        switch (action) {
            case "lookup":
            case "drop":
                if (tokens.length > 1) req.setKeyword(tokens[1]);
                break;

            case "export":
                if (tokens.length > 1) req.getParams().add(tokens[1]);
                break;

            case "define":
                if (tokens.length < 3) break;
                String flag = tokens[1];
                String keyword = tokens[2];
                req.setKeyword(keyword);
                req.getParams().add(flag);

                Definition tempDef = Factory.create(flag);
                if (tempDef != null) {
                    System.out.print(getTypeName(flag) + " definition: ");
                    String content = scanner.nextLine().trim();
                    req.getParams().add(content);
                    tempDef.setContent(content);
                    tempDef.askUserToFillData(scanner, req.getParams());
                } else {
                    System.out.println("Invalid flag: " + flag);
                }
                break;
        }
        return req;
    }

    private String getTypeName(String flag) {
        switch (flag) {
            case "-p": case "--pronoun": return "Pronunciation";
            case "-n": case "--noun": return "Noun";
            case "-a": case "--adjective": return "Adjective";
            case "-v": case "--verb": return "Verb";
            case "-s": case "--synonymous": return "Synonym";
            default: return "Word";
        }
    }
}