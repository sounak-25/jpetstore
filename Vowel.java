//Count vowel frequency in a sentence using Map.  
package Day5;
import java.util.Map;
import java.util.HashMap;
public class Vowel {

	public static void main(String[]args) {

String sentence = "Hello World";
Map<Character, Integer> vowelCount = new HashMap<>();

for (char c : sentence.toLowerCase().toCharArray()) {
    if ("aeiou".indexOf(c) != -1) {
        vowelCount.put(c, vowelCount.getOrDefault(c, 0) + 1);
    }
}
System.out.println("Vowel frequencies: " + vowelCount);

	}

}
