import java.util.*;
import java.io.*;
class svien{
    private String masv,hoten,lop,ns;
    double gpa;
    public svien(int i,String hoten,String lop,String ns,double gpa){
        this.masv="B20DCCN"+String.format("%03d", i);
        this.hoten=chuanhoahoten(hoten);
        this.lop=lop;
        this.ns=ns;
        this.gpa=gpa;
        chuanhoans();
    }
    private void chuanhoans(){
        String[] tmp=this.ns.trim().split("/");
        this.ns=String.format("%02d/%02d/%04d",Integer.parseInt(tmp[0]),Integer.parseInt(tmp[1]),Integer.parseInt(tmp[2]));
    }
    private String chuanhoahoten(String hoten){
        String[] tmp=hoten.toLowerCase().trim().split("\\s+");
        String res="";
        for(String x:tmp){
            res+=Character.toUpperCase(x.charAt(0))+x.substring(1);
            res+=" ";
        }
        return res.trim();
    }
    public Double getGpa(){
        return this.gpa;
    }
    @Override
    public String toString(){
        return this.masv+" "+this.hoten+" "+this.lop+" "+this.ns+" "+String.format("%.2f",this.gpa);
    }
}
public class J05005 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=Integer.parseInt(sc.nextLine());
        ArrayList<svien> list=new ArrayList<>();
        for(int i=1;i<=n;i++){
            svien a=new svien(i,sc.nextLine(),sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()));
            list.add(a);
        }
        Collections.sort(list,new Comparator<svien>(){
            @Override
           public int compare(svien a,svien b){
               return Double.compare(b.getGpa(),a.getGpa());
           } 
        });
        for(svien x:list) System.out.println(x);
    }
}
