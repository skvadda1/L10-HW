import java.util.Scanner;
public class L10_HW{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter two numbers:");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = a/b;
            System.out.println(a + "/" + b + "=" + c);
        }catch(ArithmeticException ex){
            System.out.println("------------Catch  block ----------------------");
            System.out.println(ex.toString());
        }catch(NumberFormatException ex){
            System.out.println("---------------------Catch block--------------------");
            System.out.println(ex.toString());
        } finally{
            System.out.println("--------------------Finally block--------------------------");
            System.out.println("ok ok, imma use this program on my math hw. maybe");
        }
    }
}