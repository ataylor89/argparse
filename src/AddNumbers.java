import argparse.ArgumentParser;
import argparse.ArgSpec;
import argparse.ParseException;
import argparse.ParseResult;
import argparse.PositionalArgs;
import java.util.List;

public class AddNumbers {

    public static Double add(List<Double> numbers) {
        Double sum = 0.0;
        for (Double number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static void main(String[] args) {
        List<Double> numbers = null;
        try {
            ArgumentParser parser = new ArgumentParser();
            ArgSpec argSpec = new ArgSpec();
            PositionalArgs positionalArgs = argSpec.getPositionalArgs();
            positionalArgs.add("numbers", ",", List.class, Double.class, "List of numbers", true);
            ParseResult result = parser.parse(argSpec, args);
            numbers = result.getParsedPositionalArg(0);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        if (numbers == null) {
            System.out.println("A list of numbers is required");
            System.exit(1);
        }
        Double sum = add(numbers);
        System.out.println(sum);
    }
}
