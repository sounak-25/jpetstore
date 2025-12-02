//Reverse a map (value to list of keys).  
package Day5;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
public class ReverseMap {

	public static void main(String[]args) {
		Map<String, String> original = Map.of("a", "apple", "b", "banana", "c", "apple");
		Map<String, List<String>> reversed = new HashMap<>();

		for (Map.Entry<String, String> entry : original.entrySet()) {
		    reversed.computeIfAbsent(entry.getValue(), k -> new ArrayList<>()).add(entry.getKey());
		}
		System.out.println(reversed);

	}

}
