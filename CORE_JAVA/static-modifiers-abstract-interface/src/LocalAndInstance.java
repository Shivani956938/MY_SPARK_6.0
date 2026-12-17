class Student{
    String name;
    double marks;
    Student(String name, double marks){
        this.name=name;
        this.marks=marks;
    }

    public void showResult(){
        String result;
        if(marks>=40){
            result="Pass";
            System.out.println("Result:" + result);
        }
        else{
            result="Fail";
            System.out.println("Result:" + result);
        }
    }
}


public class LocalAndInstance {
    public static void main(String[] args) {
        Student s = new Student("Shivani", 99.5);
        s.showResult();
    }
}
