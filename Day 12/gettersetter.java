class Stud{
    private String name;
    private int mark;
    public void setname(String name){
        this.name=name;
    }
    public void setmark(int mark){
        if(mark>0 && mark<=100){
            this.mark=mark;
        }else{
            System.out.println("invalid mark.");
        }
    }
    public String getname(){
        return name;
    }
    public int getmark(){
        return  mark;
    }
}
public class gettersetter {
    public static void main(String[] args) {
        Stud s1= new Stud();
        s1.setname("SK");
        s1.setmark(74);
        System.out.println(s1.getname());
        System.out.println(s1.getmark());
       
    }
}
