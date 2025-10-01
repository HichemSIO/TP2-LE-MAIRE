package r5a08.example.project;

public class Word {
    private String word;

    public Word(String correctWord) {
        this.word = correctWord;
    }

    public Score guess(String attempt) {
        Score score = new Score(word.length());

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == attempt.charAt(i)) {
                score.setLetter(i, Letter.CORRECT);
            } else {
                score.setLetter(i, Letter.INCORRECT);
            }
        }
        return score;
    }

}

