public class ReplaceWord {
    public static void main(String[] args) {
        String str = "I like Java programming";
        String[] words = str.split(" ");
        String oldWord = "Java";
        String newWord = "Python";

        String result = "";
        for (String word : words) {
            if (word.equals(oldWord))
                result += newWord + " ";
            else
                result += word + " ";
        }
        System.out.println("After replacement: " + result.trim());
    }
}
