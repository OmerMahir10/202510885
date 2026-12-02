class Student {
    private String studName;
    private int studRollNumber;
    private double studMarks;

    public Student() {
    }

    public Student(String studName, int studRollNumber, double studMarks) {
        this.studName = studName;
        this.studRollNumber = studRollNumber;
        this.studMarks = studMarks;
    }

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public int getStudRollNumber() {
        return studRollNumber;
    }

    public void setStudRollNumber(int studRollNumber) {
        this.studRollNumber = studRollNumber;
    }

    public double getStudMarks() {
        return studMarks;
    }

    public void setStudMarks(double studMarks) {
        this.studMarks = studMarks;
    }
}
