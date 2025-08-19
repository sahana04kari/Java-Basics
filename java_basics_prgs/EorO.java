import java.util.*;
public class EorO {

    int a;

    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        EorO num=new EorO();
        System.out.println("enter the number:");
        num.a=sc.nextInt();

        if(num.a%2==0){

            System.out.println("Even");
        }
        else{
                System.out.println("odd");
            }
            sc.close();
        }

        
    }
    

