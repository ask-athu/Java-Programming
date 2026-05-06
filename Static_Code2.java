class Demo
{
    public double radius ;
    public static double pie ;

    static
    {
        pie = 3.14;
    }

    public Demo(double R)
    {
        this.radius = R ;
    }

    public int Area()
    {
        double ans1 = (this.pie * this.radius)+2 ;
        return (ans1);
    }

    public int Perimeter()
    {
        double ans2 = 2 * (this.pie * this.radius) ;
        return (ans2);
    }

}

class Static_Code2
{
    public static void main(String A[])
    {   
        double result1 ;
        double result2 ;

        Demo obj1 = new Demo(5);
        result1 = obj1.Area();
        result2 = obj1.Perimeter();

        System.out.println(result1);
        System.out.println(result2);

        Demo obj2 = new Demo(10);
        result1 = obj2.Area();
        result2 = obj2.Perimeter();

        System.out.println(result1);
        System.out.println(result2);


    }
}