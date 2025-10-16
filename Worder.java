import java.util.Scanner;

public class Worder {
    
    public static void main(String[] args) {
        System.out.println("Welcome to Wordle! You have 6 chances to guess a 5 letter word. Yellow means it's in the word, and green means that is where the letter is!");
        HiddenWord h0 = new HiddenWord("CORGI");

        String chart = "";
        int i = 0;
        for (i = 0; i >= 6; i++) {
            System.out.println("");
            if (guessWord(h0, chart) == true) break;
            guessWord(h0, chart);
        }

        if (guessWord(h0, chart) == true) {System.out.println("YOU WIN IN" + i + " GUESSES!")} else {System.out.print("You lose... the word was " + h0.value());};
    }

    public static boolean guessWord(HiddenWord word, String chart) {
        Scanner sc = new Scanner(System.in);
        String guess = "";

        System.out.println("Please enter a guess that is 5 letters long:");

        do {
            guess = sc.nextLine();

            if (guess.length() != 5) {
                System.out.println("THAT IS NOT 5 LETTERS. TRY AGAIN:");
            }

        } while (guess.length() != 5);
        
        sc.close();
        System.out.println(word.getHint(guess.toUpperCase()));

        return word.isRight(guess);
    }
}
