public class Handel{
    public static void main(String[] arg){
        
        try{
        int a[]=new int[4];
        a[4]=30;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("invalid array index"+e);
        }
        System.out.println("after Exception");
    }
}