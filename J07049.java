import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
class sp{
    private String masp,tensp;
    private long giaban,bh;
    public sp(String masp,String tensp,long giaban,long bh){
        this.masp=masp;
        this.tensp=tensp;
        this.giaban=giaban;
        this.bh=bh;
    }
    public long getBh(){
        return this.bh;
    }
    public String getMasp(){
        return this.masp;
    }
    public long getGiaban(){
        return this.giaban;
    }
}
class kh{
    private String makh,tenkh,dc,masp,ngaymua,ngayhet;
    private long sl,tongtien;
    public kh(int makh,String tenkh,String dc,String masp,long sl,String ngaymua){
        this.makh="KH"+String.format("%02d", makh);
        this.tenkh=tenkh;
        this.dc=dc;
        this.masp=masp;
        this.sl=sl;
        this.ngaymua=ngaymua;
    }
    public String getMasp(){
        return this.masp;
    }
    public void setNgayhet(String x){
        this.ngayhet=x;
    }
    public String getNgaymua(){
        return this.ngaymua;
    }
    public String getMakh(){
        return this.makh;
    }
    public String chuanhoa(){
        String[] tmp=this.ngayhet.split("/");
        return tmp[2]+tmp[1]+tmp[0];
    }
    public long getSl(){
        return this.sl;
    }
    public void setTongtien(long x){
        this.tongtien=x;
    }
    @Override
    public String toString(){
        return this.makh+" "+this.tenkh+" "+this.dc+" "+this.masp+" "+this.tongtien+" "+this.ngayhet;
    }
}
public class J07049 {
    public static void main(String[] args) throws Exception {
        File file=new File("MUAHANG.in");
        Scanner sc=new Scanner(file);
        int t=Integer.parseInt(sc.nextLine());
        ArrayList<sp> list1=new ArrayList<>();
        ArrayList<kh> list2=new ArrayList<>();
        while(t-->0){
            sp a=new sp(sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),Long.parseLong(sc.nextLine()));
            list1.add(a);
        }
        int n=Integer.parseInt(sc.nextLine());
        for(int i=1;i<=n;i++){
            kh b=new kh(i,sc.nextLine(),sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),sc.nextLine());
            list2.add(b);
        }
        for(kh x:list2){
            for(sp y:list1){
                if(x.getMasp().equals(y.getMasp())){
                    DateTimeFormatter fmt=DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate begin=LocalDate.parse(x.getNgaymua(),fmt);
                    LocalDate tmp=begin.plusMonths(y.getBh());
                    x.setNgayhet(tmp.format(fmt));
                    x.setTongtien(y.getGiaban()*x.getSl());
                }
            }
        }
        Collections.sort(list2,new Comparator<kh>(){
            @Override
            public int compare(kh a,kh b){
                if(!a.chuanhoa().equals(b.chuanhoa())) return a.chuanhoa().compareTo(b.chuanhoa());
                return a.getMakh().compareTo(b.getMakh());
            }
        });
        for(kh x:list2) System.out.println(x);
    }
}
