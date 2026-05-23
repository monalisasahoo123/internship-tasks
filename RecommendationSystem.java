import java.util.*;

public class RecommendationSystem {

    public static void main(String[] args) {

        Map<String, List<String>> userData = new HashMap<>();

        userData.put("Alice", Arrays.asList("Laptop", "Mouse", "Keyboard"));
        userData.put("Bob", Arrays.asList("Laptop", "Monitor", "Mouse"));
        userData.put("Charlie", Arrays.asList("Keyboard", "Mouse", "Monitor"));

        String targetUser = "Alice";

        Set<String> recommendations = new HashSet<>();

        for (String user : userData.keySet()) {
            if (!user.equals(targetUser)) {
                recommendations.addAll(userData.get(user));
            }
        }

        recommendations.removeAll(userData.get(targetUser));

        System.out.println("Recommended Products for " + targetUser + ":");

        for (String item : recommendations) {
            System.out.println(item);
        }
    }
}