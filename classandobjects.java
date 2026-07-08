 class Student {
    String name;
    int rollno;
    int mobileno;
    void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Rollno: "+ rollno);
        System.out.println("Mobileno: "+ mobileno);

    }
}
 public class classandobjects {
    public static void main(String[]args){
        Student student=new Student();
        student.name="Jeevs";
        student.rollno="RCAS2025MIT012";
        Student.mobileno=6380123459;

        Student student1 = new Student();
        student.name="vettri";
        student.rollno="RCAS2025MIT013";
        student.mobleno=6350123459;

        student.showdetails();
        student.showdetails();
    }
}