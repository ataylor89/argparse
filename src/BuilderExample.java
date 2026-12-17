import argparse.ArgumentParser;
import argparse.Option;
import argparse.Options;
import argparse.ParseException;
import argparse.ParseResult;
import java.util.List;

public class BuilderExample {

    public static void main(String[] args) {
        try {
            ArgumentParser parser = new ArgumentParser();
            Options options = new Options();
            options.add(Option.builder()
                            .shortName("k")
                            .longName("key")
                            .hasArg(true)
                            .delimiter(",")
                            .type(List.class)
                            .subType(Integer.class)
                            .description("Multi-integer key")
                            .build());
            options.add(Option.builder()
                            .shortName("i")
                            .longName("inputfile")
                            .hasArg(true)
                            .description("Path to input file")
                            .build());
            options.add(Option.builder()
                            .shortName("o")
                            .longName("outputfile")
                            .hasArg(true)
                            .description("Path to output file")
                            .build());
            options.add(Option.builder()
                            .shortName("b64")
                            .longName("base64")
                            .hasArg(false)
                            .type(Boolean.class)
                            .description("Base64 encoding/decoding")
                            .build());
            options.add(Option.builder()
                            .shortName("e")
                            .longName("encrypt")
                            .hasArg(false)
                            .type(Boolean.class)
                            .description("Encrypt")
                            .build());
            options.add(Option.builder()
                            .shortName("d")
                            .longName("decrypt")
                            .hasArg(false)
                            .type(Boolean.class)
                            .description("Decrypt")
                            .build());
            options.add(Option.builder()
                            .shortName("h")
                            .longName("help")
                            .hasArg(false)
                            .type(Boolean.class)
                            .description("Help menu")
                            .build());
            options.add(Option.builder()
                            .shortName("v")
                            .longName("verbose")
                            .hasArg(false)
                            .type(Boolean.class)
                            .description("Verbose mode")
                            .build());
            ParseResult result = parser.parse(options, args);
            System.out.println(result);
        } catch (ParseException e) {
            System.out.println(e.getMessage());
        }
    }
}
