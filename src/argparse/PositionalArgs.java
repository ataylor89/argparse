package argparse;

import java.util.ArrayList;
import java.util.List;

public class PositionalArgs {

    private List<PositionalArg> positionalArgs;
    private String defaultDelimiter;

    public PositionalArgs() {
        positionalArgs = new ArrayList<>();
        defaultDelimiter = " ";
    }

    public void add(PositionalArg positionalArg) throws ParseException {
        validate(positionalArg);
        positionalArgs.add(positionalArg);
    }

    public void add(String name, String delimiter, Class type, Class subType, String description, boolean required, String value) throws ParseException {
        add(new PositionalArg(name, delimiter, type, subType, description, required, value));
    }

    public void add(String name, String delimiter, Class type, Class subType, String description, String value) throws ParseException {
        add(new PositionalArg(name, delimiter, type, subType, description, false, value));
    }

    public void add(String name, String delimiter, Class type, Class subType, String description, boolean required) throws ParseException {
        add(new PositionalArg(name, delimiter, type, subType, description, required, null));
    }

    public void add(String name, String delimiter, Class type, Class subType, String description) throws ParseException {
        add(new PositionalArg(name, delimiter, type, subType, description, false, null));
    }

    public void add(String name, Class type, String description, boolean required) throws ParseException {
        add(new PositionalArg(name, defaultDelimiter, type, String.class, description, required, null));
    }

    public void add(String name, Class type, String description) throws ParseException {
        add(new PositionalArg(name, defaultDelimiter, type, String.class, description, false, null));
    }

    public void add(String value) throws ParseException {
        add(new PositionalArg(null, defaultDelimiter, String.class, String.class, null, false, value));
    }

    public PositionalArg get(int index) {
        return positionalArgs.get(index);
    }

    public int size() {
        return positionalArgs.size();
    }

    public boolean isEmpty() {
        return positionalArgs.isEmpty();
    }

    private void validate(PositionalArg positionalArg) throws ParseException {
        Class type = positionalArg.getType();
        if (type != null && !TypeConverter.supports(type)) {
            throw new ParseException(type.getName() + " is not a supported argument type");
        }
        Class subType = positionalArg.getSubType();
        if (subType != null && !TypeConverter.supports(subType)) {
            throw new ParseException(subType.getName() + " is not a supported argument type");
        }
    }

    public void checkRequired() throws ParseException {
        for (PositionalArg positionalArg : positionalArgs) {
            String name = positionalArg.getName();
            String value = positionalArg.getValue();
            boolean required = positionalArg.isRequired();
            if (required && value == null) {
                throw new ParseException("Positional arg \"" + name + "\" is required");
            }
        }
    }

    public void setDefaultDelimiter(String defaultDelimiter) {
        this.defaultDelimiter = defaultDelimiter;
    }

    public String getDefaultDelimiter() {
        return defaultDelimiter;
    }
}
