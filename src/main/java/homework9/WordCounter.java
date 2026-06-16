/* @author <Rusa Korinteli> */

package homework9;

import java.util.HashMap;

public class WordCounter {
    public static void main(String[] args) {
        String sentence = "java git java oop java git python";
        String[] words = sentence.split(" ");

        HashMap<String, Integer> wordCount = new HashMap<>();

        for (String word : words){
            if (wordCount.containsKey(word)){
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }

        System.out.println(wordCount);
    }
}
