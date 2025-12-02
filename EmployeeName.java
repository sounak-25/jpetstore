//Create a Map where each key maps to a Set of employee names. 
package Day5;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

public class EmployeeName {

	public static void main(String[]args) {
		Map<String, Set<String>> departmentEmployees = new HashMap<>();
		departmentEmployees.put("HR", new HashSet<>(List.of("Alice", "Bob")));
		departmentEmployees.put("IT", new HashSet<>(List.of("Charlie", "David")));
		System.out.println(departmentEmployees);
		
	}

}
