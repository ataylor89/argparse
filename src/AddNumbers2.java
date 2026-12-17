import argparse.ArgumentParser;
import argparse.ArgSpec;
import argparse.Options;
import argparse.ParseException;
import argparse.ParseResult;
import argparse.PositionalArgs;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class AddNumbers2 {

    public static Double add(List<Double> numbers) {
        Double sum = 0.0;
        for (Double number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static void main(String[] args) {
        List<Double> numbers = null;
        String outputfile = null;
        try {
            ArgumentParser parser = new ArgumentParser();
            ArgSpec argSpec = new ArgSpec();
            PositionalArgs positionalArgs = argSpec.getPositionalArgs();
            positionalArgs.add("numbers", ",", List.class, Double.class, "List of numbers", true);
            Options options = argSpec.getOptions();
            options.add("o", "outputfile", true, "Path to output file");
            ParseResult result = parser.parse(argSpec, args);
            numbers = result.getParsedPositionalArg(0);
            outputfile = result.getParsedOptionValue("outputfile");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        if (numbers == null) {
            System.out.println("A list of numbers is required");
            System.exit(1);
        }
        Double sum = add(numbers);
        String output = sum.toString();
        if (outputfile == null) {
            System.out.println(output);
        }
        else {
            Path path = Path.of(outputfile);
            try {
                Files.writeString(path, output);
            } catch (IOException e) {
                System.out.println(e);
            }
        }
    }
}
