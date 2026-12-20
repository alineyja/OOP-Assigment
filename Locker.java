public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be >= 1");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }
    public boolean isFree() {
        return owner == null;
    }
    public boolean put(Student student) {
        if (student == null || !isFree() || student.getBagSize() > size) {
            return false;
        }
        this.owner = student;
        return true;
    }
    public Student take() {
        Student prevOwner = this.owner;
        this.owner = null;
        return prevOwner;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public Student getOwner() {
        return owner;
    }
    public String getStatusString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l";
    }
    public String getReportString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + " l, empty " + getEmptySpace() + " l";
    }
}