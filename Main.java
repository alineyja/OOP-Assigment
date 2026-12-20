import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = readInitialLockers(scanner);
        if (room == null) {
            return;
        }

        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }
            processCommand(room, line);
        }
    }

    private static LockerRoom readInitialLockers(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String capLine = scanner.nextLine().trim();
            if (capLine.isEmpty()) {
                continue;
            }
            int capacity;
            try {
                capacity = Integer.parseInt(capLine);
            } catch (NumberFormatException e) {
                System.out.println("Error: capacity must be an integer");
                continue;
            }

            LockerRoom room;
            try {
                room = new LockerRoom(capacity);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }

            int added = 0;
            boolean errorOccurred = false;
            while (added < capacity && scanner.hasNextLine()) {
                String sizesLine = scanner.nextLine().trim();
                if (sizesLine.isEmpty()) {
                    continue;
                }
                String[] tokens = sizesLine.split("\\s+");
                for (int i = 0; i < tokens.length && added < capacity; i++) {
                    try {
                        int size = Integer.parseInt(tokens[i]);
                        room.addLocker(size);
                        added++;
                    } catch (NumberFormatException e) {
                        System.out.println("Error: locker size must be an integer");
                        errorOccurred = true;
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        errorOccurred = true;
                        break;
                    }
                }
                if (errorOccurred) {
                    break;
                }
            }

            if (!errorOccurred && added == capacity) {
                return room;
            }
        }
        return null;
    }

    private static void processCommand(LockerRoom room, String line) {
        String[] words = line.split("\\s+");
        String cmd = words[0];

        switch (cmd) {
            case "put":
                if (words.length != 3) {
                    System.out.println("Error: usage: put <name> <bagSize>");
                    return;
                }
                try {
                    int size = Integer.parseInt(words[2]);
                    Student student = new Student(words[1], size);
                    System.out.println(room.put(student));
                } catch (NumberFormatException e) {
                    System.out.println("Error: a bag must have 1-100 l");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                break;

            case "take":
                if (words.length != 2) {
                    System.out.println("Error: usage: take <name>");
                    return;
                }
                System.out.println(room.take(words[1]));
                break;

            case "where":
                if (words.length != 2) {
                    System.out.println("Error: usage: where <name>");
                    return;
                }
                System.out.println(room.where(words[1]));
                break;

            case "status":
                System.out.println(room.getStatus());
                break;

            case "report":
                System.out.println(room.getReport());
                break;

            case "task4":
                if (words.length != 2) {
                    System.out.println("Error: usage: task4 <6-digit-barcode>");
                    return;
                }
                runTask4(words[1]);
                break;

            default:
                System.out.println("Error: unknown command");
        }
    }

    public static void runTask4(String barcode) {
        if (barcode == null || barcode.length() != 6) {
            System.out.println("Error: barcode must have 6 digits");
            return;
        }
        int[] bags = new int[6];
        for (int i = 0; i < 6; i++) {
            char ch = barcode.charAt(i);
            if (ch < '0' || ch > '9') {
                System.out.println("Error: barcode must contain only digits");
                return;
            }
            int d = ch - '0';
            bags[i] = (d + 1) * 5;
        }

        LockerRoom room = new LockerRoom(6);
        int[] defaultSizes = {10, 20, 20, 30, 50, 80};
        for (int s : defaultSizes) {
            room.addLocker(s);
        }

        for (int i = 0; i < 6; i++) {
            System.out.println(room.put(new Student("S" + (i + 1), bags[i])));
        }
        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));
        System.out.println(room.put(new Student("S7", 40)));
        System.out.println(room.put(new Student("S8", 15)));
        System.out.println(room.getReport());
    }
}