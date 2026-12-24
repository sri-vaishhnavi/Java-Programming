interface GPS{
    void navigate();
}
interface musicplayer(){
    void playmusic();
}
class car implements GPS.musicplayer{
    //implementing gps method
    public void navigate(){
        System.out.println("GPS navigation started");
    }
    //implementing musicplayer method
    public void playmusic(){
        System.out.println("music started");
    }
}
public class interface{
    public static void main(String[]args){
        car obj = new car();
        obj.navigate();
        obj playmusic();
    }
}