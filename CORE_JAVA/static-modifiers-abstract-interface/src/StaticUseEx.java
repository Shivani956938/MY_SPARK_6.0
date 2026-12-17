class Student2{
    int rollNumber;
    String name;
    static String instituteName = "CodeForSuccess";
    Student2(int rollNumber, String name){
        this.rollNumber=rollNumber;
        this.name=name;
    }
    public void showDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Institute name : " + instituteName);
    }
}

public class StaticUseEx {
    public static void main(String[] args) {
        Student2 s1 = new Student2(101, "Shivani");
        s1.showDetails();
        Student2 s2 = new Student2(102, "Rani");
        s2.showDetails();
        Student2 s3 = new Student2(103, "Kiran");
        s3.showDetails();
        Student2.instituteName="SPARK6.0";
        System.out.println("--------------------After change---------------------");
        s1.showDetails();
        s2.showDetails();
        s3.showDetails();



    }

}
