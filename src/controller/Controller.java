package controller;

import entity.Definition;
import entity.Factory;
import entity.MeaningDef;
import entity.Word;
import model.Request;
import service.Dictionary;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class Controller {
    private final Map<String, Consumer<Request>> actionMap = new HashMap<>();

    public Controller() {
        actionMap.put("lookup", this::handleLookup);
        actionMap.put("define", this::handleDefine);
        actionMap.put("drop", this::handleDrop);
        actionMap.put("export", this::handleExport);
    }

    public void handle(Request request) {
        if (request == null || request.getAction() == null) return;

        Consumer<Request> action = actionMap.get(request.getAction());
        if (action != null) {
            action.accept(request);
        } else {
            System.out.println("Invalid action: " + request.getAction());
        }
    }

    private void handleLookup(Request request) {
        if (request.getKeyword() == null) return;
        Word word = Dictionary.instance().lookup(request.getKeyword());
        System.out.println(word != null ? word : "Word not found.");
    }

    private void handleDefine(Request req) {
        if (req.getKeyword() == null || req.getParams().size() < 2) return;

        String flag = req.getParams().get(0);
        String content = req.getParams().get(1);

        Definition def = Factory.create(flag);
        if (def != null) {
            def.setContent(content);
            if (def instanceof MeaningDef && req.getParams().size() >= 4) {
                ((MeaningDef) def).setSentence(req.getParams().get(2));
                ((MeaningDef) def).setSentenceMeaning(req.getParams().get(3));
            }
            Dictionary.instance().define(req.getKeyword(), def);
        }
    }

    private void handleDrop(Request req) {
        if (req.getKeyword() == null) return;
        Dictionary.instance().drop(req.getKeyword());
    }

    private void handleExport(Request req) {
        if (req.getParams().isEmpty()) return;
        Dictionary.instance().export(req.getParams().get(0));
    }
}