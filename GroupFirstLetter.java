//Group items by their first letter using Map of Lists. 
package Day5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
public class GroupFirstLetter {

	public static void main(String[]args) {
		
		List<String> items = List.of("apple", "banana", "apricot", "blueberry");
		Map<Character, List<String>> grouped = new HashMap<>();

		for (String item : items) {
		    char first = item.charAt(0);
		    grouped.computeIfAbsent(first, k -> new ArrayList<>()).add(item);
		}
		System.out.println(grouped);

	}

}
