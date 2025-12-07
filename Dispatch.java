class A{
    void show(){
        System.out.println("Inside A ");
    }

}
class B extends A{
    
    void show(){
        System.out.println("Inside B ");
    }

}
class C extends B{
    void show(){
        System.out.println("Inside C ");
    }

}
class Dispatch{
    public static void main(String []arg){
        A a=new A();
        B b=new B();
        C c=new C();
        A r;
        r=a;
        r.show();
        r=c;
        r.show();
        r=b;
        r.show();

    }
}

    
