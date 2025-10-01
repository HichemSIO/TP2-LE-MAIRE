package r5a08.example.project;



public class Score {
    private Letter[] letters;

    public Score(int length) {
        letters = new Letter[length];
    }

    public void setLetter(int index, Letter letter) {
        letters[index] = letter;
    }

    public Letter letter(int index) {
        return letters[index];
    }
}

