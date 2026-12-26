import java.util.*;
import java.io.*;
public class J07029 {
    static int[] a=new int[1000005];
    public static void nto(){
        for(int i=0;i<1000005;i++) a[i]=1;
        a[0]=0;
        a[1]=0;
        for(int i=2;i<=Math.sqrt(1000005);i++){
            if(a[i]==1){
                for(int j=i*i;j<1000005;j+=i) a[j]=0;
            }
        }
    }
    public static void main(String[] args) throws Exception{
        FileInputStream file=new FileInputStream("DATA.in");
        ObjectInputStream sc=new ObjectInputStream(new BufferedInputStream(file));
        ArrayList<Integer> list=(ArrayList<Integer>)sc.readObject();
        nto();
        TreeMap<Integer,Integer> mp=new TreeMap<>(new Comparator<Integer>(){
            @Override
            public int compare(Integer a,Integer b){
                return b-a;
            }
        });
        for(int x:list){
            if(a[x]==1){
                mp.put(x,mp.getOrDefault(x,0)+1);
            }
        }
        int cnt=0;
        for(Map.Entry<Integer,Integer> x:mp.entrySet()){
            System.out.println(x.getKey()+" "+x.getValue());
            cnt++;
            if(cnt==10) return;
        }
    }
}
