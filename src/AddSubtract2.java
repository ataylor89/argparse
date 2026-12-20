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
import java.util.List;

public class AddSubtract2 {

    public static String encrypt(String message, List<Integer> key) {
        char[] input = message.toCharArray();
        char[] output = new char[input.length];
        int keylen = key.size();
        for (int i = 0; i < input.length; i++) {
            int keyValue = key.get(i % keylen);
            int source = (int) input[i];
            int target = source + keyValue;
            output[i] = (char) target;
        }
        return new String(output);
    }

    public static String decrypt(String message, List<Integer> key) {
        char[] input = message.toCharArray();
        char[] output = new char[input.length];
        int keylen = key.size();
        for (int i = 0; i < input.length; i++) {
            int keyValue = key.get(i % keylen);
            int source = (int) input[i];
            int target = source - keyValue;
            output[i] = (char) target;
        }
        return new String(output);
    }

    public static void main(String[] args) {
        String message = null;
        List<Integer> key = null;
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
            options.add("k", "key", true, ",", List.class, Integer.class, "Multi-integer key", true);
            Option inputfileOption = options.add("i", "inputfile", true, "Path to input file");
            options.add("o", "outputfile", true, "Path to output file");
            options.add("b64", "base64", false, Boolean.class, "Base64 encoding/decoding");
            Option encryptFlag = options.add("e", "encrypt", false, Boolean.class, "Encrypt");
            Option decryptFlag = options.add("d", "decrypt", false, Boolean.class, "Decrypt");
            groups.add("message", Policy.REQUIRE_ONE_AND_ONLY_ONE, messageArg, inputfileOption);
            groups.add("direction", Policy.REQUIRE_ONE_AND_ONLY_ONE, encryptFlag, decryptFlag);
            ArgSpec argSpec = new ArgSpec(positionalArgs, options, groups);
            ParseResult result = parser.parse(argSpec, args);
            message = result.getPositionalArg(0);
            key = result.getParsedOptionValue("key");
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
        if (encrypt) {
            if (base64) {
                String encrypted = encrypt(message, key);
                byte[] encoded = Base64.getEncoder().encode(encrypted.getBytes());
                output = new String(encoded);
            }
            else {
                output = encrypt(message, key);
            }
        }
        else {
            if (base64) {
                byte[] buffer = Base64.getDecoder().decode(message.getBytes());
                String decoded = new String(buffer);
                output = decrypt(decoded, key);
            }
            else {
                output = decrypt(message, key);
            }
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
