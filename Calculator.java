import java.util.*;
public class Calculator
{
    public static void main(String args[])
    {
       System.out.println("===== BASIC CALCULATOR =====");
       System.out.println("Choose the operation you want to perform(1-5)");
       System.out.println("1.ADDITION"+"\n"+"2.SUBTRACTION"+"\n"+"3.MULTIPLICATION"+"\n"+"4.DIVISION"+"\n"+"5.EXIT");
       
       Scanner sc = new Scanner(System.in);
       int choice = sc.nextInt();
       
       if (choice==5)
           System.out.println("Thankyou for using calculator.");
       
       else if(choice>=1 && choice<=4)
       {
          System.out.println("Enter first number");
          double n1 = sc.nextDouble();
          
          System.out.println("Enter second number");
          double n2 = sc.nextDouble();
          
          double ans=0.0;
          switch(choice)
          {
             case 1:
               ans=n1+n2;
               System.out.println("Your answer is "+ans);
               break;
               
             case 2:
               ans=n1-n2;
               System.out.println("Your answer is "+ans);
               break;
               
             case 3:
               ans=n1*n2;
               System.out.println("Your answer is "+ans);
               break;
               
             case 4:
                if(n2!=0)
                {
                   ans=n1/n2;
                   System.out.println("Your answer is "+ans);
                }
                else
                   System.out.println("Cannot divide by zero");
               
                break;
              
           }
           System.out.println("Thankyou for using calculator.");
        }
        
        else
        System.out.println("Invalid choice");
        
        sc.close();
    }
    
}
