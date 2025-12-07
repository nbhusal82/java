import java.util.Scanner;
class student{
    String name,address;
    int id;
    void setdata()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a name");
        System.out.println("enter a id");
        System.out.println("enter a address");
        name=sc.next();
        id=sc.nextInt();
        address=sc.next();
     }
 final void display()
{
    System.out.println("The student name is : "+name);
    System.out.println("The student id is : "+id);
    System.out.println("The student address is: "+address);
}}
class teacher extends student{
    String course;
    void setdata()
    {
    super.setdata();
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a course");
    course=sc.next();
    }
    void display()
    {
        super.display();
        System.out.println("The course is "+course);
    }
}
public class sup{
    public static void main(String[]arg)
    {
        teacher t=new teacher();
        t.setdata();
        System.out.println("!!!!!!!!!!!!!!!!!!");
        t.display();
    }
}