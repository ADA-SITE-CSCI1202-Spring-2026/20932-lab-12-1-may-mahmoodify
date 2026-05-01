//the first task
/* import java.util.HashMap;

public class ProductStock {
    public static void main(String[] args) {
        HashMap<String, Integer> stock = new HashMap<>();

        // ===== TODO 1 =====
        stock.put("Laptop", 5);
        stock.put("Mouse", 20);
        stock.put("Keyboard", 10);
        stock.put("Monitor", 3);

        System.out.println("All products:");
        // ===== TODO 2 =====
        stock.forEach((product, quantity) -> 
            System.out.println(product + " -> " + quantity)
        );

        System.out.println("\nLow stock products:");
        // ===== TODO 3 =====
        stock.forEach((product, quantity) -> {
            if (quantity < 6) {
                System.out.println(product + " -> " + quantity);
            }
        });
    }
} */
//The second task
/*import java.util.HashSet;

public class UsernameChecker {
    public static void main(String[] args) {

        HashSet<String> usernames = new HashSet<>();

        // ===== TODO 1 =====
        // Add usernames
        usernames.add("ali");
        usernames.add("leyla");
        usernames.add("murad");
        usernames.add("ali");     // duplicate
        usernames.add("nigar");
        usernames.add("leyla");   // duplicate

        System.out.println("Unique usernames:");
        // ===== TODO 2 =====
        // Print all usernames using forEach lambda
        usernames.forEach(name -> System.out.println(name));

        System.out.println("\nChecking username:");
        String newUsername = "ali";

        // ===== TODO 3 =====
        if (usernames.contains(newUsername)) {
            System.out.println("Username already taken");
        } else {
            usernames.add(newUsername);
            System.out.println("Username added");
        }
    }
}*/
//The third problem
/*@FunctionalInterface
interface DiscountCalculator {
    // ===== TODO 1 =====
    // Method named calculate
    double calculate(double price);
}

public class DiscountDemo {
    public static void main(String[] args) {

        // ===== TODO 2 =====
        // Lambda for 10% discount
        DiscountCalculator tenPercent = price -> price * 0.9;

        // ===== TODO 3 =====
        // Lambda for 25% discount
        DiscountCalculator twentyFivePercent = price -> price * 0.75;

        double price = 100;

        // ===== TODO 4 =====
        System.out.println("Final price after 10% discount: " 
                           + tenPercent.calculate(price));

        // ===== TODO 5 =====
        System.out.println("Final price after 25% discount: " 
                           + twentyFivePercent.calculate(price));
    }
}*/
//Problem 4 - we should have one abstract method
/*@FunctionalInterface
interface NumberChecker {
    boolean check(int number);
}

public class LambdaFixTask {
    public static void main(String[] args) {

        // Lambda implements the single abstract method
        NumberChecker isEven = number -> number % 2 == 0;

        System.out.println(isEven.check(10));  // true
        System.out.println(isEven.check(7));   // false
    }
}*/
//Question 5
/*import java.util.HashMap;

@FunctionalInterface
interface GradeRule {
    boolean test(int grade);
}

public class GradeFilter {
    public static void main(String[] args) {

        HashMap<String, Integer> grades = new HashMap<>();

        grades.put("Ali", 85);
        grades.put("Leyla", 92);
        grades.put("Murad", 55);
        grades.put("Nigar", 70);
        grades.put("Kamran", 40);

        // ===== TODO 1 =====
        // Passed rule: grade >= 50
        GradeRule passedRule = grade -> grade >= 50;

        // ===== TODO 2 =====
        // Excellent rule: grade >= 90
        GradeRule excellentRule = grade -> grade >= 90;

        System.out.println("Passed students:");
        // ===== TODO 3 =====
        grades.forEach((name, grade) -> {
            if (passedRule.test(grade)) {
                System.out.println(name + " -> " + grade);
            }
        });

        System.out.println("\nExcellent students:");
        // ===== TODO 4 =====
        grades.forEach((name, grade) -> {
            if (excellentRule.test(grade)) {
                System.out.println(name + " -> " + grade);
            }
        });
    }
}*/
//Problem 6
/*public class ThreadLambdaTask {
    public static void main(String[] args) {

        // ===== TODO 1 =====
        // Create a thread using lambda
        Thread t = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread: " + i);
            }
        });

        // ===== TODO 2 =====
        // Start the thread
        t.start();

        System.out.println("Main method finished.");
    }
}*/
//Task 7
/*public class ThreadBug {
    public static void main(String[] args) {

        Thread t = new Thread(() -> {
            System.out.println("Running in another thread");
        });

        //we should use t.start() instead of t.run()
        t.start();

        System.out.println("Main finished");
    }
}*/
//Question 8
/*import java.util.HashMap;

public class VisitCounter {
    public static void main(String[] args) throws InterruptedException {

        HashMap<String, Integer> visits = new HashMap<>();

        visits.put("home", 0);
        visits.put("about", 0);
        visits.put("contact", 0);

        Thread user1 = new Thread(() -> {
            // ===== TODO 1 =====
            // Increase "home" and "about" visits
            visits.put("home", visits.get("home") + 1);
            visits.put("about", visits.get("about") + 1);
        });

        Thread user2 = new Thread(() -> {
            // ===== TODO 2 =====
            // Increase "home" and "contact" visits
            visits.put("home", visits.get("home") + 1);
            visits.put("contact", visits.get("contact") + 1);
        });

        // ===== TODO 3 =====
        user1.start();
        user2.start();

        // ===== TODO 4 =====
        user1.join();
        user2.join();

        System.out.println(visits);
    }
}*/
//Exercise 9
/*public class CounterRaceCondition {

    static int counter = 0;

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (CounterRaceCondition.class) {
                    counter++;
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (CounterRaceCondition.class) {
                    counter++;
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Counter: " + counter);
    }
}*/
