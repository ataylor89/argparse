import argparse.ArgSpec;
import argparse.ArgumentParser;
import argparse.Groups;
import argparse.Option;
import argparse.Options;
import argparse.ParseException;
import argparse.ParseResult;
import argparse.Policy;
import argparse.PositionalArg;
import argparse.PositionalArgs;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

public class Rot88 {

    /*
     * The maximum code point in the Unicode character encoding system.
     *
     * For example, the code point 97 maps to the character 'a',
     * and the code point 12460 (30AC in hex) maps to a character in the Japanese syllabary.
     *
     * Keep in mind that the prefix 0x denotes hexadecimal notation.
     *
     * 0x10FFFF is hexadecimal notation for the decimal value 1,114,111.
     *
     * We actually don't use this constant... I end up hard-coding it...
     * But I thought it would be nice to define it, and add a comment.
     *
     * Cf. java.lang.Character.MAX_CODE_POINT
     */
    public static final int MAX_UNICODE = 0x10FFFF;

    public static String rot88(String message) {
        StringBuilder builder = new StringBuilder();
        for (char input : message.toCharArray()) {
            int source = (int) input;
            int target = (source + 0x88000) % 0x110000;
            char output = (char) target;
            builder.append(output);
        }
        return builder.toString();
    }

    public static void main(String[] args) {
        String message = null;
        String inputfile = null;
        String outputfile = null;
        Boolean base64 = null;
        Boolean encrypt = null;
        Boolean decrypt = null;
        try {
            ArgumentParser parser = new ArgumentParser();
            PositionalArgs positionalArgs = new PositionalArgs();
            Options options = new Options();
            Groups groups = new Groups();
            PositionalArg messageArg = positionalArgs.add("message", "The message to be encrypted or decrypted");
            Option inputfileOption = options.add("i", "inputfile", true, "Path to input file");
            options.add("o", "outputfile", true, "Path to output file");
            options.add("b64", "base64", false, Boolean.class, "Base64 encoding/decoding");
            options.add("e", "encrypt", false, Boolean.class, "Encrypt");
            options.add("d", "decrypt", false, Boolean.class, "Decrypt");
            groups.add("message", Policy.REQUIRE_ONE_AND_ONLY_ONE, messageArg, inputfileOption);
            ArgSpec argSpec = new ArgSpec(positionalArgs, options, groups);
            ParseResult result = parser.parse(argSpec, args);
            message = result.getPositionalArg(0);
            inputfile = result.getParsedOptionValue("inputfile");
            outputfile = result.getParsedOptionValue("outputfile");
            base64 = result.getParsedOptionValue("base64", false);
            encrypt = result.getParsedOptionValue("encrypt", false);
            decrypt = result.getParsedOptionValue("decrypt", false);
        } catch (ParseException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        if (inputfile != null) {
            Path path = Path.of(inputfile);
            try {
                message = Files.readString(path);
            } catch (IOException e) {
                System.out.println(e);
                System.exit(1);
            }
        }
        String output = null;
        if (base64) {
            if (encrypt) {
                String encrypted = rot88(message);
                byte[] encoded = Base64.getEncoder().encode(encrypted.getBytes());
                output = new String(encoded);
            }
            else if (decrypt) {
                byte[] buffer = Base64.getDecoder().decode(message.getBytes());
                String decoded = new String(buffer);
                output = rot88(decoded);
            }
            else {
                System.err.println("A direction is required for base64 encoding");
                System.exit(1);
            }
        }
        else {
            output = rot88(message);
        }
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
