package argparse;

import java.util.ArrayList;
import java.util.List;

public class PositionalArgs {

    private List<PositionalArg> positionalArgs;

    public PositionalArgs() {
        positionalArgs = new ArrayList<>();
    }

    public void add(PositionalArg positionalArg) throws ParseException {
        validate(positionalArg);
        positionalArgs.add(positionalArg);
    }

    public void add(String description, String delimiter, Class type, Class subType, String value) throws ParseException {
        add(new PositionalArg(description, delimiter, type, subType, value));
    }

    public void add(String description, String delimiter, Class type, Class subType) throws ParseException {
        add(new PositionalArg(description, delimiter, type, subType, null));
    }

    public void add(String description, Class type, Class subType) throws ParseException {
        add(new PositionalArg(description, " ", type, subType, null));
    }

    public void add(String description, Class type) throws ParseException {
        add(new PositionalArg(description, " ", type, String.class, null));
    }

    public void add(String description) throws ParseException {
        add(new PositionalArg(description, " ", String.class, String.class, null));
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
}
