class clg {
    void clgdetail(){
        System.out.println("Management ");
    }
}
class staff extends clg{
    void staffdetail(){
        System.out.println("Staff");
    }
}
class student extends staff{
    void studentdetail(){
        System.out.println("Student");
}
    }
    public class multilevel{
        public static void main(String[]agrs){
            student obj= new student();
            obj.clgdetail();
            obj.staffdetail();
            obj.studentdetail();
        }
    }
    
