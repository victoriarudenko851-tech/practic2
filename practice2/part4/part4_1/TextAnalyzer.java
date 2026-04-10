package part4.part4_1;

public class TextAnalyzer {
    private final String text;

    public TextAnalyzer(String text) {
        this.text = text;
    }

    public int wordCount() {
        return text.trim().split("\\s+").length;
    }

    public String longestWord() {
        String[] words = text.trim().split("\\s+");
        String result = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > result.length()) {
                result = words[i];
            }
        }
        return result;
    }

    public String reverseWords() {
        String[] words = text.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(words[i]);
        }
        return sb.toString();
    }

    public int countOccurrences(String target) {
        String src = text.toLowerCase();
        String tgt = target.toLowerCase();
        int count = 0;
        int pos = 0;
        while (true) {
            pos = src.indexOf(tgt, pos);
            if (pos == -1) break;
            count++;
            pos += tgt.length();
        }
        return count;
    }

    public boolean isPalindrome() {
        String cleaned = text.replaceAll("[^a-zA-Zа-яА-ЯёЁ]", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    @Override
    public String toString() {
        return text;
    }

    public static void main(String[] args) {
        TextAnalyzer ta = new TextAnalyzer("Java Programming is Fun and Java is Powerful");

        System.out.println("Текст: " + ta);
        System.out.println("Слов: " + ta.wordCount());
        System.out.println("Самое длинное слово: " + ta.longestWord());
        System.out.println("Слова наоборот: " + ta.reverseWords());
        System.out.println("'Java' встречается: " + ta.countOccurrences("java") + " раз(а)");
        System.out.println("'is' встречается: " + ta.countOccurrences("is") + " раз(а)");
        System.out.println("Палиндром: " + ta.isPalindrome());

        System.out.println();

        TextAnalyzer palindrome = new TextAnalyzer("А роза упала на лапу Азора");
        System.out.println("Текст: " + palindrome);
        System.out.println("Палиндром: " + palindrome.isPalindrome());
    }
}
