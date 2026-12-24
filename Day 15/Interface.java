interface GPS{
    void navigate();
}
interface Musicplayer {
    void playmusic();
}
class car implements GPS,Musicplayer{
    public void navigate(){
        System.out.println("GPS navigation system");
    }
    public void playmusic(){
        System.out.println("MUSIC started");
    }
}
public class Interface {
    public static void main(String[] args) {
        car obj=new car();
        obj.navigate();
        obj.playmusic();
    }
    
}
