//Nested Map: Department -> Employee -> Salary. 
package Day5;
import java.util.Map;
import java.util.HashMap;
public class NestedMap {

	public static void main(String[]args) {
		Map<String, Map<String, Integer>> company = new HashMap<>();

		Map<String, Integer> hr = Map.of("Alice", 50000, "Bob", 55000);
		Map<String, Integer> it = Map.of("Charlie", 60000, "David", 65000);

		company.put("HR", hr);
		company.put("IT", it);


	}

}
