public class stringbulider {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Hello");
        sb.append(" World"); 
        System.out.println(sb);              // Hello World
        
        sb.insert(5,"!");
        System.out.println(sb);              //Hello! World
        
        sb.delete(5,12);
        System.out.println(sb);              //Hello
        sb.append(" Java");                  //Hello Java
        
        sb.deleteCharAt(5);  
        System.out.println(sb);              //HelloJava
        
        sb.replace(5,9," world"); 
        System.out.println(sb);              //Hello world
        
        sb.reverse();
        System.out.println(sb);             //dlrow olleH
        sb.reverse();                       //Hello world
        
        System.out.println(sb.length());    //11
        
        System.out.println(sb.charAt(0));   //H
        
        System.out.println(sb.capacity());  //21
        
        sb.setCharAt(5,'!');
        System.out.println(sb);            //Hello!world
        
    }
}
