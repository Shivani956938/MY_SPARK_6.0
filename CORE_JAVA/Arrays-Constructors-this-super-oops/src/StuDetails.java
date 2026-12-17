public class StuDetails {
    public static void main(String[] args) {
        Student[] stu = new Student[3];
        stu[0] = new Student("Shivani", 78);
        stu[1] = new Student("Rani", 68);
        stu[2] = new Student("Kiran", 58);
        for(int i=0; i<stu.length; i++){
            System.out.println("Name:" + stu[i].name);
            System.out.println("Marks:" + stu[i].marks);
        }



    }
}
