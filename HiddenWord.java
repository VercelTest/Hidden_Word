public class HiddenWord {
    private String word;

    public HiddenWord(String w) {
        word = w;
    }

    public int length() {
        return word.length();
    }

    public boolean isRight(String g) {
        String lcWord = word.toLowerCase(); 
        String lcg = g.toLowerCase();

        return lcWord.equals(lcg);
    }

    public String value() {
        return word;
    }

    public String getHint(String guess) {
        String output = "";
        String lcWord = word.toLowerCase(); 
        String lcguess = guess.toLowerCase();

        for (int i = 0; i < lcWord.length(); i++){
            if (lcWord.charAt(i) == lcguess.charAt(i)) {
                output += ConsoleColors.GREEN + guess.charAt(i);
            } else if (lcWord.indexOf(lcguess.charAt(i)) != -1) {
                output += ConsoleColors.YELLOW + guess.charAt(i);
            } else {
                output += ConsoleColors.RESET + guess.charAt(i);
            }
        }

        output += ConsoleColors.RESET;
        return output;
    }
}