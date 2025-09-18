package se.iths.yunuscan;

public class ArrayUtil {
    String[] words;

    public ArrayUtil(String[] args) {
        this.words = args;

    }

    public void printWords() {
        for (String word : words) {
            System.out.print(word + " ");
        }
        System.out.println();
    }
}
