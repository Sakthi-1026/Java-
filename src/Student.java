public class Student {
    public int getRollno() {
        return rollno;
    }

    public Student() {
        System.out.println("creating objects for Student");
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    private int rollno;
}
