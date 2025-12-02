//Count unique words in a sentence using Set. 
package Day5;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class CountUnique {

	public static void main(String[]args) {
		String sentence = "this is a test this is only a test";
		Set<String> uniqueWords = new HashSet<>(List.of(sentence.split("\\s+")));

		System.out.println("Unique word count: " + uniqueWords.size());
		System.out.println("Unique words: " + uniqueWords);
	}

}
