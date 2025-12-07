class parent{
    void display(){
        System.out.println("hello I am first Class");
    }
}
class child extends parent{
    void show(){
        
        System.out.println("HELLO I AM SECOND CLASS");
    }
}
public class inher{
    public static void main(String []arg)
    {
        child C=new child();
        // C.display();
        System.out.println();
        C.show();
    }
}