class Student3 {
    int marks;

    String getResult() {
        if (marks >= 40) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
}

public class StudentResult {
    public static void main(String[] args) {
        Student3 s = new Student3();
		s.marks = 65;
		String result = s.getResult();

        System.out.println(result);
    }
}