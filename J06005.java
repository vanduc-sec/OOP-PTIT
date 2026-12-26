import java.util.*;
class kh{
    private String makh,tenkh,gt,ns,dc;
    public kh(int makh,String tenkh,String gt,String ns,String dc){
        this.makh="KH"+String.format("%03d", makh);
        this.tenkh=tenkh;
        this.gt=gt;
        this.ns=ns;
        this.dc=dc;
    }
    public String getMakh(){
        return this.makh;
    }
    @Override
    public String toString(){
        return this.tenkh+" "+this.dc+" ";
    }
}
class mh{
    private String mamh,tenmh,dvi;
    private long gimua,giban;
    public mh(int mamh,String tenmh,String dvi,long gimua,long giban){
        this.mamh="MH"+String.format("%03d", mamh);
        this.tenmh=tenmh;
        this.dvi=dvi;
        this.gimua=gimua;
        this.giban=giban;
    }
    public String getMamh(){
        return this.mamh;
    }
    public long getGiaban(){
        return this.giban;
    }
    @Override
    public String toString(){
        return this.tenmh+" "+this.dvi+" "+this.gimua+" "+this.giban+" ";
    }
}
class hd{
    private String mahd,makh,mamh;
    private long sl;
    public hd(int mahd,String makh,String mamh,long sl){
        this.mahd="HD"+String.format("%03d", mahd);
        this.makh=makh;
        this.mamh=mamh;
        this.sl=sl;
    }

    public String getMahd() {
        return mahd;
    }

    public String getMakh() {
        return makh;
    }

    public String getMamh() {
        return mamh;
    }

    public long getSl() {
        return sl;
    }
    
}
public class J06005 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=Integer.parseInt(sc.nextLine());
        ArrayList<kh> list1=new ArrayList<>();
        ArrayList<mh> list2=new ArrayList<>();
        for(int i=1;i<=n;i++){
            kh a=new kh(i,sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine());
            list1.add(a);
        }
        n=Integer.parseInt(sc.nextLine());
        for(int i=1;i<=n;i++){
            mh b=new mh(i,sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),Long.parseLong(sc.nextLine()));
            list2.add(b);
        }
        n=Integer.parseInt(sc.nextLine());
        for(int i=1;i<=n;i++){
            hd c=new hd(i,sc.next(),sc.next(),sc.nextLong());
            System.out.print(c.getMahd()+" ");
            for(kh x:list1){
                if(x.getMakh().equals(c.getMakh())){
                    System.out.print(x);
                    break;
                }
            }
            for(mh x:list2){
                if(x.getMamh().equals(c.getMamh())){
                    System.out.print(x);
                    System.out.println(c.getSl()+" "+(c.getSl()*x.getGiaban()));
                }
            }
        }
    }
}
