// Use LinkedHashSet to maintain insertion order 
package Day5;
import java.util.Set;
import java.util.LinkedHashSet;
public class Insertion {

	public static void main(String[]args) {
		Set<String> orderedSet = new LinkedHashSet<>();
		orderedSet.add("apple");
		orderedSet.add("banana");
		orderedSet.add("cherry");

		System.out.println("Ordered Set: " + orderedSet);
		
	}

}
