package argparse;

public class ArgSpec {
    
    private PositionalArgs positionalArgs;
    private Options options;
    private Groups groups;

    public ArgSpec() {
        positionalArgs = new PositionalArgs();
        options = new Options();
        groups = new Groups();
    }

    public PositionalArgs getPositionalArgs() {
        return positionalArgs;
    }

    public Options getOptions() {
        return options;
    }

    public Groups getGroups() {
        return groups;
    }
}
