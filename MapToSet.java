//Convert Map values into a Set. 
package Day5;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class MapToSet {

	public static void main(String[]args) {
		Map<String, String> map = Map.of("1", "apple", "2", "banana", "3", "apple");
		Set<String> valueSet = new HashSet<>(map.values());
		System.out.println("Unique values: " + valueSet);
		
	}

}
