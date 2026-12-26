import java.util.*;
import java.io.*;
public class J07015 {
    static int[] a=new int[10005];
    public static void nto(){
        for(int i=0;i<10005;i++) a[i]=1;
        a[0]=0;
        a[1]=0;
        for(int i=2;i<=Math.sqrt(10005);i++){
            if(a[i]==1){
                for(int j=i*i;j<10005;j+=i) a[j]=0;
            }
        }
    }
    public static void main(String[] args) throws Exception{
        FileInputStream fi=new FileInputStream("SONGUYEN.in");
        ObjectInputStream sc=new ObjectInputStream(new BufferedInputStream(fi));
        ArrayList<Integer> list=(ArrayList<Integer>)sc.readObject();
        nto();
        TreeMap<Integer,Integer> mp=new TreeMap<>();
        for(int x:list){
            if(a[x]==1)
            mp.put(x,mp.getOrDefault(x, 0)+1);
        }
        for(Map.Entry<Integer,Integer> x:mp.entrySet()){
            System.out.println(x.getKey()+" "+x.getValue());
        }
    }
}
