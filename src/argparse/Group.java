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

    public boolean compliesWithPolicy() {
        int numProvided = 0;
        int numArguments = arguments.size();
        switch (policy) {
            case REQUIRE_ONE_AND_ONLY_ONE:
                for (Argument argument : arguments) {
                    String value = argument.getValue();
                    if (value != null) {
                        numProvided++;
                    }
                }
                return numProvided == 1;
            case REQUIRE_AT_MOST_ONE:
                for (Argument argument : arguments) {
                    String value = argument.getValue();
                    if (value != null) {
                        numProvided++;
                    }
                }
                return numProvided <= 1;
            case REQUIRE_ALL:
                for (Argument argument : arguments) {
                    String value = argument.getValue();
                    if (value != null) {
                        numProvided++;
                    }
                }
                return numProvided == numArguments;
            default:
                return true;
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
