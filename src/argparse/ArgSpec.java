package argparse;

public class ArgSpec {
    
    private PositionalArgs positionalArgs;
    private Options options;

    public ArgSpec() {
        positionalArgs = new PositionalArgs();
        options = new Options();
    }

    public PositionalArgs getPositionalArgs() {
        return positionalArgs;
    }

    public Options getOptions() {
        return options;
    }
}
