public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be >= 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }
    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("Error: locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }
    public String put(Student student) {
        if (student == null) {
            return "Error: student cannot be null";
        }
        if (findLockerByStudentName(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null
                        || current.getSize() < best.getSize()
                        || (current.getSize() == best.getSize() && current.getNumber() < best.getNumber())) {
                    best = current;
                }
            }
        }
        if (best == null) {
            return "Error: no free locker for " + student.getName();
            }

        best.put(student);
        return student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }
    public String take(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Error: student name cannot be empty";
        }
        Locker locker = findLockerByStudentName(name.trim());
        if (locker == null) {
            return "Error: " + name.trim() + " has no locker";
        }
        locker.take();
        return name.trim() + " took the bag from locker " + locker.getNumber();
    }
    public String where(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Error: student name cannot be empty";
        }
        Locker locker = findLockerByStudentName(name.trim());
        if (locker == null) {
            return "Error: " + name.trim() + " has no locker";
        }
        return name.trim() + ": locker " + locker.getNumber();
    }
    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(lockers[i].getStatusString());
            if (i < count - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            sb.append(locker.getReportString()).append("\n");
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += locker.getSize();
                bagsVolume += locker.getOwner().getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }
        sb.append("Occupied lockers: ").append(occupiedCount).append(" of ").append(count).append("\n");
        sb.append("Free volume: ").append(freeVolume).append(" l\n");
        sb.append("Occupied volume: ").append(occupiedVolume)
          .append(" l (bags ").append(bagsVolume)
          .append(" l, empty ").append(emptyVolume).append(" l)");
        return sb.toString();
    }

    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return lockers.length;
    }
    private Locker findLockerByStudentName(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }
        return null;
        }
}