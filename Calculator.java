import java.util.*;
public class Calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        Scanner sc1=new Scanner(System.in);
      int button = sc1.nextInt();
        switch(button) {
            case 1: int add=a+b;
            System.out.println(add);
            break;
            case 2: int sub=a-b;
            System.out.println(sub);
            break;
            case 3: int mul=a*b;
            System.out.println(mul);
            break;
            case 4: int div=a/b;
            System.out.println(div);
            break;
            case 5: int mod=a%b;
            System.out.println(mod);
            break;
            default: System.out.println("Invalid Action");

        }
    }

}
