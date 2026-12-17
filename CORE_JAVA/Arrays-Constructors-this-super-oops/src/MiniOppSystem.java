class User{
    String name;
    String email;
    User(String name, String email){
        this.name=name;
        this.email=email;
    }

    void showProfile(){
        System.out.println("Name : " + name);
        System.out.println("Email : " + email);
    }
}

class Student1 extends User{
    String courseName;
    Student1(String name, String email, String courseName){
        super(name, email);
        this.courseName=courseName;
    }
    @Override
    void showProfile(){
        System.out.println("Showing the Student information........");
        super.showProfile();
        System.out.println("CourseName : " + courseName);
    }
}

class Trainer extends User{
    String subject;
    Trainer(String name, String email, String subject){
        super(name, email);
        this.subject=subject;
    }
    @Override
    void showProfile(){
        System.out.println("Showing the Trainer information........");
        super.showProfile();
        System.out.println("Subject name : " + subject);
    }
}

public class MiniOppSystem {
    public static void main(String[] args) {
        User u1 = new Student1("Shivani Rao", "shivanirao666@gmail.com", "Java");
        u1.showProfile();
        User u2 = new Trainer("Ashwani Sir", "rao666@gmail.com", "Java");
        u2.showProfile();
    }
}
