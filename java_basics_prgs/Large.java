import java.util.*;
public class Large {
    int a;
    int b;
    int c;

    public static void main(String[] args) {


        Scanner sc =new Scanner(System.in);
        Large num=new Large();

        System.out.println("enter the number a:");
        num.a=sc.nextInt();
        System.out.println("enter the number b:");
        num.b=sc.nextInt();
        System.out.println("enter the number c:");
        num.c=sc.nextInt();

        // First IF: checks if 'a' is greater than or equal to both 'b' and 'c'
        if(num.a >=num.b && num.a >=num.c){
            System.out.println("largest number is"+num.a);
        }
        // ELSE IF: if the above condition fails, then check if 'b' is greater than or equal to both 'a' and 'c'
        else if(num.b >=num.a && num.b>=num.c){

                System.out.println("largest number is"+num.b);
            }
        else{
            // ELSE: if both above conditions fail, automatically 'c' is the largest
                System.out.println("largest number is:"+num.c);
            }
        }




        
    }
