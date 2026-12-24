import java.util.*;
import java.io.*;
public class J07085 {
    public static long tong(String so){
        long sum=0;
        for(int i=0;i<so.length();i++) sum+=(so.charAt(i)-'0');
        return sum;
    }
    public static void main(String[] args) throws Exception {
       ObjectInputStream ob=new ObjectInputStream(new FileInputStream("DATA.in"));
       ArrayList<String> list= (ArrayList<String>)ob.readObject();
       for(String s:list){
        String so="";
       for(int i=0;i<s.length();i++){
           if(Character.isDigit(s.charAt(i))) so+=s.charAt(i);
       }
       if(so.charAt(0)=='0'){
           int id=0;
           for(int i=0;i<so.length();i++){
               if(so.charAt(i)!='0'){
                   id=i;
                   break;
               }
           }
           if(id==0) so="0";
           else so=so.substring(id);
       }
       System.out.println(so+" "+tong(so));
    }
    }
}
