import java.util.Scanner;

public class WordCensor {
    public static void main(String[] args) {
        // TODO: Read a full sentence from the user using Scanner.nextLine()
        // TODO: Replace each banned word with exactly ***: dang, nuts, oops, yikes
        // TODO: Print the result prefixed with: Censored:
        // NOTE: Tests require exactly three asterisks (no ****) for every replacement
        Scanner sc = new Scanner(System.in);
        System.out.print("Example Input: ");
        String og = sc.nextLine();
        String fin = og.replace("dang", "***").replace("nuts", "***").replace("oops", "***").replace("yikes", "***");
        System.out.println("Censored: " + fin);
    }
}
