package string;
import java.util.Scanner;
class read_word {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.next(); // stops at space
        System.out.println("You entered: " + word);
    }
}
