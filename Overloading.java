
 class Overloading{
    static int sum(int a ,int b)
    {
     return a+b;
    }
    static float sum(float a ,float b)
    {
        return a+b;
    }
    static double sum(double a,double b, double c)
    {
        return a+b+c;
    }
    public static void main(String []arg)
    {
        System.out.println(sum(2,4));
        System.out.println(sum(2.3f,4.5f));
        System.out.println(sum(2,4.6,9));
    }
}