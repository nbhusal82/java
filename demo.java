class distance{
private int feet;
private int inches;
public void setdata(int ft, int inc)
{
feet=ft;
inches=inc;
}
public distance add(distance a)
{ distance  dis=new distance();
 dis.feet=this.feet+a.feet;
 dis.inches=this.inches +a.inches;
 dis.feet=dis.feet+ dis.inches/12;
dis.inches=dis.inches%12;
return dis;

} 
public void display()
{
System.out.println("The feet is"+feet);
System.out.println("The inches is"+inches);

}
}
class demo
{
public static void main(String []arg)
{
distance d=new distance();
distance d1=new distance();
distance d2=new distance();
d.setdata(3,3);
d1.setdata(2,11);
d2=d.add(d1);

d.display();
d1.display();
d2.display();
}
}