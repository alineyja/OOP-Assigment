public class TestRunner {
    private static int testNum = 1;
    public static void main(String[] args) {
        System.out.printf("%-3s | %-30s | %-35s | %-35s | %-6s%n",
                "#", "Input", "Expected", "Actual", "Result");
        System.out.println("-".repeat(120));
        LockerRoom room = createDefaultRoom();
        check("put Aliya 15", "Aliya -> locker 2 (20 l)",
                room.put(new Student("Aliya", 15)));
        check("put Erlan 20", "Erlan -> locker 3 (20 l)",
                room.put(new Student("Erlan", 20)));
        check("put Mina 1", "Mina -> locker 1 (10 l)",
                room.put(new Student("Mina", 1)));
        check("put Timur 100", "Error: no free locker for Timur",
                room.put(new Student("Timur", 100)));
        check("put Aliya 5", "Error: Aliya already has a locker",
                room.put(new Student("Aliya", 5)));
        String actualBagHigh;
        try {
            new Student("Dana", 120);
            actualBagHigh = "No error";
        } catch (IllegalArgumentException e) {
            actualBagHigh = e.getMessage();
        }
        check("new Student(Dana, 120)", "Error: a bag must have 1-100 l", actualBagHigh);

        String actualBagZero;
        try {
            new Student("Dana", 0);
            actualBagZero = "No error";
        } catch (IllegalArgumentException e) {
            actualBagZero = e.getMessage();
        }
        check("new Student(Dana, 0)", "Error: a bag must have 1-100 l", actualBagZero);
        String actualLockerInvalid;
        try {
            new Locker(1, 0);
            actualLockerInvalid = "No error";
        } catch (IllegalArgumentException e) {
            actualLockerInvalid = e.getMessage();
        }
        check("new Locker(1, 0)", "Error: a locker size must be 1-100", actualLockerInvalid);
        check("where Aliya", "Aliya: locker 2", room.where("Aliya"));
        check("take Aliya", "Aliya took the bag from locker 2", room.take("Aliya"));
        check("take Bob", "Error: Bob has no locker", room.take("Bob"));
    }
    private static LockerRoom createDefaultRoom() {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) {
            room.addLocker(s);
        }
        return room;
    }
    private static void check(String input, String expected, String actual) {
        String status = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.printf("%-3d | %-30s | %-35s | %-35s | %-6s%n",
                testNum++, input, expected, actual, status);
    }
}