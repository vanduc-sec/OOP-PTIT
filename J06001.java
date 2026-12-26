import java.util.*;
import java.io.*;
class sp{
    private String maloai,tensp;
    private long gia1,gia2;
    public sp(String maloai,String tensp,long gia1,long gia2){
        this.maloai=maloai;
        this.tensp=tensp;
        this.gia1=gia1;
        this.gia2=gia2;
    }
    public String getTensp(){
        return this.tensp;
    }
    public String getMaloai(){
        return this.maloai;
    }
    public long getGia1(){
        return this.gia1;
    }
    public long getGia2(){
        return this.gia2;
    }
}
class hd{
    private String ma,mahd;
    private long sl;
    public hd(int i,String ma,long sl){
        this.ma=ma;
        this.mahd=ma+"-"+String.format("%03d",i);
        this.sl=sl;
    }
    public long tongtien(long x){
        return this.sl*x;
    }
    public String layma(){
        return this.ma.substring(0,2);
    }
    public String layloai(){
        return this.ma.substring(2);
    }
    public Double giamgia(){
        if(this.sl>=150) return 0.5;
        else if(this.sl>=100) return 0.3;
        else if(this.sl>=50) return 0.15;
        return 0.0;
    }
    public String getMahd(){
        return this.mahd;
    }
}
public class J06001 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=Integer.parseInt(sc.nextLine());
        ArrayList<sp> list1=new ArrayList<>();
        ArrayList<hd> list2=new ArrayList<>();
        while(t-->0){
            sp a=new sp(sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),Long.parseLong(sc.nextLine()));
            list1.add(a);
        }
        int n=Integer.parseInt(sc.nextLine());
        for(int i=1;i<=n;i++){
            hd b=new hd(i,sc.next(),sc.nextLong());
            list2.add(b);
        }
        for(hd x:list2){
            for(sp y:list1){
                if(x.layma().equals(y.getMaloai())){
                    long gia=0;
                    if(x.layloai().equals("1")) gia=y.getGia1();
                    else gia=y.getGia2();
                    long tong=x.tongtien(gia);
                    long tiengiam=Math.round(x.giamgia()*tong);
                    System.out.println(x.getMahd()+" "+y.getTensp()+" "+tiengiam+" "+(tong-tiengiam));
                    break;
                }
            }
        }
    }
}
