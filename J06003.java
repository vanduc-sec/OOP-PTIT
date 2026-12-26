import java.util.*;
class sv{
    private String masv,hoten,sodt,tennhom;
    private int sonhom;
    public sv(String ma,String ten,String dt,int nh){
        this.masv=ma;
        this.hoten=ten;
        this.sodt=dt;
        this.sonhom=nh;
    }
    public int getSonhom(){
        return this.sonhom;
    }
    public void setTennhom(String x){
        this.tennhom=x;
    }
    @Override
    public String toString(){
        return this.masv+" "+this.hoten+" "+this.sodt;
    }
}
class nhom{
    private String ten;
    private int stt;
    public nhom(String ten,int stt){
        this.ten=ten;
        this.stt=stt;
    }
    public int getStt(){
        return this.stt;
    }
    @Override
    public String toString(){
        return this.ten;
    }
}
public class J06003 {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int m=sc.nextInt();
       sc.nextLine();
       ArrayList<sv> list1=new ArrayList<>();
       ArrayList<nhom> list2=new ArrayList<>();
       while(n-->0){
           sv a=new sv(sc.nextLine(),sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()));
           list1.add(a);
       }
       for(int i=1;i<=m;i++){
           nhom b=new nhom(sc.nextLine(),i);
           list2.add(b);
       }
       int q=sc.nextInt();
       while(q-->0){
           int id=sc.nextInt();
           System.out.printf("DANH SACH NHOM %d:\n", id);
           for(sv x:list1){
               if(x.getSonhom()==id)  System.out.println(x);
           }
           System.out.print("Bai tap dang ky: ");
           for(nhom x:list2){
               if(x.getStt()==id) System.out.println(x);
           }
       }
    }
}
