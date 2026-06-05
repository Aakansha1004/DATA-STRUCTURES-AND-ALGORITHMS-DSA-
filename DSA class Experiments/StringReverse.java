import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        // Reverse entire string character by character
        String reversed = new StringBuilder(sentence).reverse().toString();

        System.out.println("Reversed Sentence: " + reversed);
    }
}
