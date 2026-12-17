public class studentdetails {
    String name;
    int rollno;
    int mark;
    void displaydetail(){
        System.out.println("Name:"+name);
        System.out.println("Roll No.:"+rollno);
        System.out.println("Mark: "+mark);
    }
    public static void main(String[] args) {
        studentdetails s1= new studentdetails();
        s1.name="Shiva";
        s1.rollno=90;
        s1.mark=98;
        studentdetails s2= new studentdetails();
        s2.name="vasanth";
        s2.rollno=112;
        s2.mark=93;
        s1.displaydetail();
        s2.displaydetail();
    }   
}
