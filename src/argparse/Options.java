package argparse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Options {

    private Map<String, Option> options;

    public Options() {
        options = new HashMap<>();
    }

    public void add(Option option) throws ParseException {
        validate(option);
        String shortName = option.getShortName();
        String longName = option.getLongName();
        options.put(shortName, option);
        options.put(longName, option);
    }

    public void add(String shortName, String longName, boolean hasArg, String delimiter, Class type, Class subType, String description, String value) throws ParseException {
        add(new Option(shortName, longName, hasArg, delimiter, type, subType, description, value));
    }

    public void add(String shortName, String longName, boolean hasArg, String delimiter, Class type, Class subType, String description) throws ParseException {
        add(new Option(shortName, longName, hasArg, delimiter, type, subType, description, null));
    }

    public void add(String shortName, String longName, boolean hasArg, Class type, String description) throws ParseException {
        add(new Option(shortName, longName, hasArg, " ", type, String.class, description, null));
    }

    public void add(String shortName, String longName, boolean hasArg, String description) throws ParseException {
        add(new Option(shortName, longName, hasArg, null, String.class, String.class, description, null));
    }

    public boolean has(String name) {
        return options.containsKey(name);
    }

    public Option get(String name) throws ParseException {
        if (!options.containsKey(name)) {
            throw new ParseException("Unknown option: " + name);
        }
        return options.get(name);
    }

    public int count() {
        return (int) options.values().stream().distinct().count();
    }

    public List<Option> distinct() {
        return options.values().stream().distinct().toList();
    }

    private void validate(Option option) throws ParseException {
        String shortName = option.getShortName();
        String longName = option.getLongName();
        if (shortName == null || longName == null || shortName.isBlank() || longName.isBlank()) {
            throw new ParseException("Option shortName and longName are required");
        }
        Class type = option.getType();
        if (type != null && !TypeConverter.supports(type)) {
            throw new ParseException(type.getName() + " is not a supported option type");
        }
        Class subType = option.getSubType();
        if (subType != null && !TypeConverter.supports(subType)) {
            throw new ParseException(subType.getName() + " is not a supported option type");
        }
    }
}
