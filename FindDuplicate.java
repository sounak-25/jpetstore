//Find duplicate words using a combination of Map and Set. 
package Day5;
import java.util.HashSet;
import java.util.Set;
public class FindDuplicate {

	public static void main(String[]args) {
		String sentence = "this is a test this is only a test";
		Set<String> seen = new HashSet<>();
		Set<String> duplicates = new HashSet<>();

		for (String word : sentence.split("\\s+")) {
		    if (!seen.add(word)) {
		        duplicates.add(word);
		    }
		}
		System.out.println("Duplicate words: " + duplicates);
	}

}
