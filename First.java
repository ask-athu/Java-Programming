// Code this is similar to OOP.cpp 
// In java Addresses are termed as HashCode (which are in HexaDecimal)
// Good Practice : Always provide default constuctor !!

class Arithemetic
{
    public int No1;
    public int No2;

    public Arithemetic()
    {
        this.No1 = 0;
        this.No2 = 0;
    }

    public Arithemetic(int A, int B)
    {
        this.No1 = A;
        this.No2 = B;
    }

    public int Addition()
    {
        int Ans = 0;
        Ans = this.No1 + this.No2;
        
        return (Ans);
    }

    public int Substraction()
    {
        int Diff = 0;
        Diff = this.No1 - this.No2;

        return (Diff);
    }
}

class First
{
    public static void main(String A[])
    {
        // System.out.println("Inside Main()");

        Arithemetic obj1 = new Arithemetic(11,10);
        int result = 0;

        result = obj1.Addition();
        System.out.println("Addition is : " + result );     // + operator : Concatination 

        result = obj1.Substraction();
        System.out.println("Difference is : " + result);

    }
}