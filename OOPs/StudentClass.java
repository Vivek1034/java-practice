
class Student{
    // final 
    String name="vivek";
    int rol;
    double precent;

    Student(String name,int rol,double precent){
        this.name=name;
        this.rol=rol;
        this.precent=precent;
     }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Roll: "+rol);
        System.out.println("Precentage: "+precent);
    }
}
public class StudentClass {
    public static void main(String[] args) {
        Student s1 = new Student("John", 2, 9.8);
        
        s1.display();
    }
} 
