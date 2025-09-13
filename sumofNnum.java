import java.util.*;
public class sumofNnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("entre the number:");
        int num = sc.nextInt();
        int count=0;
        for(int i=1;i<=num;i++){
            count=count+i;
        }
     System.out.println(count);
    }
}