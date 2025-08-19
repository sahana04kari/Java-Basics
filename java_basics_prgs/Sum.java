import java.util.Scanner;

public class Sum {
    int a;
    int b;
    
    public static void main(String[] args) {
    
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number a:");
        Sum num=new Sum();
        num.a=sc.nextInt();

        System.out.println("Enter the number b:");
        num.b=sc.nextInt();

        int sum=num.a+num.b;


        System.out.println("sum is:"+ sum);



        sc.close();

    }
       
}
