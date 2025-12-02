//Store a Set of Maps representing multiple user profiles. 
package Day5;
import java.util.Set;
import java.util.Map;
import java.util.HashSet;
public class MultipleUser {

	public static void main(String[]args) {
		Set<Map<String, String>> userProfiles = new HashSet<>();

		Map<String, String> user1 = Map.of("name", "Alice", "role", "HR");
		Map<String, String> user2 = Map.of("name", "Bob", "role", "IT");

		userProfiles.add(user1);
		userProfiles.add(user2);

		System.out.println(userProfiles);
		
	}

}
