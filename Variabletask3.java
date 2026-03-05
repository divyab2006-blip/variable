import java.util.Scanner;
 class Variabletask3
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        String a=sc.nextLine();
        System.out.println ("name:" + a);
        int b =sc.nextInt();
        System.out.println("score:"+b);
        String c=sc.next();
        System.out.println("dept:"+c);
        double  Grade=b/100.0*10.0;
        System.out.println("Grade:"+Grade);
        double total=b/100;
        System.out.println("total:"+total);
    }
}
