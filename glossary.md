# Glossary of terms

## Introduction

I thought it would help to compile a glossary of terms that are used in my source code.

## Glossary

| Term | Definition | Examples |
| ---- | ---------- | -------- |
| Algorithm | An algorithm is a list of instructions | List algorithms (Quicksort, Quickselect, Binary Search), Tree algorithms (Binary search tree, Red-black tree), Graph algorithms (Snakes and ladders), Stack algorithms (mathematical expression parsing and evaluation), Queue algorithms (Priority queue), Cryptography algorithms (AddSubtract, ROT13, ROT88, XOR, RSA) |
| Binding | A program that interfaces with a program written in another language | Encrypt.java is a Java binding for rsa/encrypt.py |
| Cipher | A cipher is a cryptography algorithm. A cipher is an algorithm for encrypting or decrypting a message. | AddSubtract, ROT13, ROT88, XOR, RSA |
| Ciphertext | An encrypted message; encrypted information ||
| Data structure | A data structure is a strategy for storing data | Arrays, lists (e.g. Python's built-in list type), linked lists, stacks, queues, maps, hash maps (e.g. java.util.HashMap), tree maps (e.g. java.util.TreeMap, which is based on a red-black tree), dictionaries (e.g. Python's built-in dict type), binary search trees, red-black trees, priority queues, graphs |
| Decode | To convert code into human-readable data | ASCII, Unicode |
| Encode | To convert human-readable data into code | ASCII, Unicode |
| Input validation | Input validation is the process of making sure that an input meets the requirements ||
| Keyword | A keyword is a reserved word (e.g. int, char, public, private, class, interface, extends, implements, static, void, etc). There are many definitions of "keyword", but I like this definition, because it's simple, easy to remember, and intuitive. The [Perl documentation](https://learn.perl.org/docs/keywords.html) appears to support this definition. | int, char, public, private, class, interface, extends, implements, static, void, [Java keywords](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/_keywords.html), [Python keywords](https://docs.python.org/3/reference/lexical_analysis.html#keywords), [Perl keywords](https://learn.perl.org/docs/keywords.html), [Ruby keywords](https://docs.ruby-lang.org/en/master/syntax/keywords_rdoc.html) |
| Model | (1) An algorithm, a procedure, a system, a list of instructions (2) A small-scale representation of something that is large (3) A concrete example of something abstract | A model for predicting the weather |
| Option | An option is a command-line argument that is prefixed by a single hyphen (-) or a double hyphen (--). A single hyphen denotes a short name (e.g. -v) and a double hyphen denotes a long name (e.g. --verbose). An option can accept an argument, but it doesn't have to. When an option accepts an argument, it gets its argument from the token that follows. When an option does not accept an argument, it is called a flag or a switch. An option can be required or not required (optional), depending on the choice of the programmer. Options are distinguished from positional arguments, which are not prefixed by a hyphen. | In the commands, `python -c "print('hello world')"` and `python -m json data.json`, the options are -c and -m, and they both accept an argument. |
| Parser | A parser is a tool that reads an input, deciphers an input, and produces a parse tree or a parse result, which makes the input easier to work with and understand. (Etymology: from the Latin word "pars, partis" which means "part" or "parts") | Command-line argument parser, HTML parser, XML parser, JSON parser, YAML parser, CSV parser, SQL parser, compilers and interpeters, natural language parser |
| Pipeline | A pipeline is a sequence of steps. It has a start and a finish. It has connotations of building and deploying. | Build pipeline, deploy pipeline, CI/CD pipeline |
| Plaintext | An unencrypted message; unencrypted information ||
| Protocol | A protocol is a set of rules that allow a client and a server to communicate | IP, TCP, UDP, HTTP, HTTPS, FTP, SFTP, SOAP, SMTP, IMAP |
| Rule | A rule is an if statement | `if is_leap_year: print('There are 366 days in the year')` |
| Rule (absolute) | An absolute rule is a rule that has no exceptions | `if True: print('hello world')` |
| System | (1) An algorithm, a procedure, a list of instructions (2) A set of parts that work together and form a whole | Operating system, computer system, system of linear equations, digestive system, respiratory system, systematic thinking |
