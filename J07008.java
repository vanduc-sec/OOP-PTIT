import java.util.*;
import java.io.*;
public class J07008 {
    static int n;
    static int[] a;
    static int[] b;
    public static void Try(int i){
        for(int j=0;j<=1;j++){
            b[i]=j;
            if(i==n-1) check();
            else{
                Try(i+1);
            }
        }
    }
    public static void check(){
        ArrayList<Integer> tmp=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(b[i]==1) tmp.add(a[i]);
        }
        if(tmp.size()<2) return;
        for(int i=0;i<tmp.size()-1;i++){
            if(tmp.get(i)>tmp.get(i+1)) return;
        }
        String s="";
        for(int i=0;i<tmp.size();i++) s+=tmp.get(i)+" ";
        res.add(s.trim());
    }
    static ArrayList<String> res=new ArrayList<>();
    public static void main(String[] args) throws Exception{
        File file=new File("DAYSO.in");
        Scanner sc=new Scanner(file);
        n=sc.nextInt();
        a=new int[n];
        b=new int[n];
        for(int i=0;i<n;i++) a[i]=sc.nextInt();
        Try(0);
        Collections.sort(res);
        for(String s:res) System.out.println(s);
    }
}
