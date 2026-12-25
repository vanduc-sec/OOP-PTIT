package oopptit;
import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
class gamethu{
    private String manc,tennc,begin,end;
    public gamethu(String manc,String tennc,String begin,String end){
        this.manc=manc;
        this.tennc=tennc;
        this.begin=begin;
        this.end=end;
    }
    public long tg(){
        DateTimeFormatter fmt=DateTimeFormatter.ofPattern("HH:mm");
        LocalTime be=LocalTime.parse(this.begin,fmt);
        LocalTime en=LocalTime.parse(this.end,fmt);
        return Duration.between(be,en).toMinutes();
    }
    @Override
    public String toString(){
        long minutes=this.tg();
        return this.manc+" "+this.tennc+" "+minutes/60+" "+"gio"+" "+minutes%60+" "+"phut";
    }
}
public class J05011 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        ArrayList<gamethu> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            gamethu a=new gamethu(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine());
            list.add(a);
        }
        Collections.sort(list,new Comparator<gamethu>(){
            @Override
            public int compare(gamethu a,gamethu b){
                return Long.compare(b.tg(), a.tg());
            }
        });
        for(gamethu x:list) System.out.println(x);
    }
}
