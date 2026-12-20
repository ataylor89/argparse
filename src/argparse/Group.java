package argparse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Group {

    private String name;
    private Policy policy;
    private List<Argument> arguments;

    public static final String DEFAULT_NAME = "anonymous";
    public static final Policy DEFAULT_POLICY = Policy.NO_REQUIREMENTS;

    public Group() {
        name = DEFAULT_NAME;
        policy = DEFAULT_POLICY;
        arguments = new ArrayList<>();
    }

    public Group(String name) {
        this.name = name;
        policy = DEFAULT_POLICY;
        arguments = new ArrayList<>();
    }

    public Group(String name, Policy policy) {
        this.name = name;
        this.policy = policy;
        arguments = new ArrayList<>();
    }

    public Group(String name, Argument ... args) {
        this(name);
        Collections.addAll(arguments, args);
    }
    
    public Group(String name, Policy policy, Argument ... args) {
        this(name, policy);
        Collections.addAll(arguments, args);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    public Policy getPolicy() {
        return policy;
    }

    public void checkPolicy() throws ParseException {
        switch (policy) {
            case REQUIRE_ONE_AND_ONLY_ONE:
                int numProvided = (int) arguments.stream().filter(a -> a.getValue() != null).count();
                if (numProvided != 1) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("One of the following arguments is required:\n");
                    int groupSize = arguments.size();
                    for (int i = 0; i < groupSize; i++) {
                        Argument argument = arguments.get(i);
                        builder.append("- " + argument.getName());
                        if (i + 1 < groupSize) {
                            builder.append("\n");
                        }
                    }
                    String errorMessage = builder.toString();
                    throw new ParseException(errorMessage);
                }
        }
    }

    public void addArgument(Argument arg) {
        arguments.add(arg);
    }

    public void addArguments(Argument ... args) {
        Collections.addAll(arguments, args);
    }

    public void setArguments(List<Argument> args) {
        arguments = args;
    }

    public List<Argument> getArguments() {
        return arguments;
    }
}
