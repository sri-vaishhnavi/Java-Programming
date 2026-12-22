class icecream{
    void icecreamflavours(){
        System.out.println("Made with fresh milk, cream, sugar, natural fruit extracts, cocoa powder, vanilla essence, nuts, and delicious flavouring ingredients to give a rich, creamy, and refreshing taste.");
    }
}
class vennila extends icecream{
    void nila(){
        System.out.println("Smooth and creamy flavour with delicious vanilla essence.");
    }
}
class blackcurrent extends vennila{
    void black(){
        System.out.println("Sweet and tangy flavour made with blackcurrant fruit.");
    }
}
public class icecreamm{
    public static void main(String[]args){
        vennila v = new vennila();
        blackcurrent b = new blackcurrent();

        v.icecreamflavours();
        v.nila();
        b.black();
    }
}