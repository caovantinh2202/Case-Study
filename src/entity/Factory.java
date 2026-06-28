package entity;

public class Factory {

    public static Definition createDefinition(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null");
        }


        switch (type.toLowerCase()) {
            case "-n":
            case "--noun":
                return new NounDefinition();

            case "-v":
            case "--verb":
                return new VerbDefinition();

            case "-a":
            case "-adj":
            case "--adjective":
                return new AdjDefinition();


            case "-p":
            case "--p":
            case "--pronoun":
                return new Pronunciation();

            case "-s":
            case "--synonymous":
                return new Synonym();

            default:
                throw new IllegalArgumentException("Invalid type: " + type);
        }
    }


    public static Definition create(String type) {
        return createDefinition(type);
    }
}