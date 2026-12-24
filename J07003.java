import java.util.*;
import java.io.*;
import java.math.*;
public class J07003 {
    public static void main(String[] args) throws Exception {
        File file=new File("DATA.in");
        Scanner sc=new Scanner(file);
        String s=sc.nextLine();
        int n=s.length();
        while(n>1){
            int m=n/2;
            BigInteger a=new BigInteger(s.substring(0,m));
            BigInteger b=new BigInteger(s.substring(m));
            BigInteger tmp=a.add(b);
            System.out.println(tmp);
            s=tmp+"";
            n=s.length();
        }
    }
}
