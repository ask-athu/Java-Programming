import java.io.*;

class AgeCheck extends Exception
{
    public AgeCheck ( String str )
    {
        super(str);
    }
}

class UserDefException 
{
    public static void main ( String A[] ) throws IOException
    {
            int age = 0;

            InputStreamReader iobj  = new InputStreamReader (System.in);
            BufferedReader br = new BufferedReader(iobj);

            System.out.println("Enter your Age : ");
            age = Integer.parseInt(br.readLine());

            try {
            if (age < 18)
            {
                throw new AgeCheck ("UnderAge \nAccess Denied!");
            }
            else 
            {
                System.out.println("Access Granted! ");
            }
            }
            catch (AgeCheck a)
            {
                System.out.println(a);
            }
        
    }
}