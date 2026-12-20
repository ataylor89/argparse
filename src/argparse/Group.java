package argparse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Group {

    private Policy policy;
    private List<Argument> arguments;

    public static final Policy DEFAULT_POLICY = Policy.REQUIRE_ONE_AND_ONLY_ONE;

    public Group() {
        policy = DEFAULT_POLICY;
        arguments = new ArrayList<>();
    }

    public Group(Policy policy) {
        this.policy = policy;
        arguments = new ArrayList<>();
    }

    public Group(Argument ... args) {
        policy = DEFAULT_POLICY;
        arguments = new ArrayList<>();
        Collections.addAll(arguments, args);
    }
    
    public Group(Policy policy, Argument ... args) {
        this.policy = policy;
        arguments = new ArrayList<>();
        Collections.addAll(arguments, args);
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
