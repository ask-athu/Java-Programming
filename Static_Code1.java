class Demo
{
    public int i ;
    public int j ;
    public static int k ;

    static
    {
        k = 51;
    }

    public Demo()
    {
        this.i = 11;
        this.j = 13;
    }

    public void fun()
    {
        System.out.println(this.i);
        System.out.println(this.j);
        System.out.println(Demo.k);
    }

    public static void gun()
    {
        System.out.println(Demo.k);
    }
}

class Static_Code1
{
    public static void main(String A[])
    {
        Demo obj1 = new Demo();
        obj1.fun();

        Demo.gun();
    }
}