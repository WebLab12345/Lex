import java.util.*;

public class simpleLexical {
    // Set of keywords
    static Set<String> keywords = new HashSet<>(Arrays.asList(
        "int", "float", "if", "else", "while", "for", "char", "return", "void"
    ));

    // Check if character is an operator
    static boolean isOperator(char ch) {
        return "+-*/=<>".indexOf(ch) != -1;
    }

    // Check if character is a punctuation
    static boolean isPunctuation(char ch) {
        return ";,(){}".indexOf(ch) != -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a line of code:");
        String input = scanner.nextLine();
        scanner.close();

        // Delimiters: space and all symbols
        String delimiters = " +-*/=<>;,(){}";
        StringTokenizer tokenizer = new StringTokenizer(input, delimiters, true);

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken().trim();

            if (token.isEmpty()) continue;

            if (keywords.contains(token)) {
                System.out.println(token + " -> Keyword");
            } else if (token.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {
                System.out.println(token + " -> Identifier");
            } else if (token.matches("[0-9]+")) {
                System.out.println(token + " -> Number");
            } else if (token.length() == 1 && isOperator(token.charAt(0))) {
                System.out.println(token + " -> Operator");
            } else if (token.length() == 1 && isPunctuation(token.charAt(0))) {
                System.out.println(token + " -> Punctuation");
            } else {
                System.out.println(token + " -> Unknown");
            }
        }
    }
}
