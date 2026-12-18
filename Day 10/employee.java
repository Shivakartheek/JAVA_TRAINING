public class employee {
    String name;
    int salary;
    void displaydetails(){
        System.out.println("name: "+name);
        System.out.println("salary: "+salary);
    }
    static void largest(employee e1,employee e2){
        if(e1.salary>e2.salary){
            System.out.println("higest salary: "+e1.salary);
            System.out.println("name: "+e1.name);

        }
        else{
            System.out.println("higest salary: "+e2.salary);
            System.out.println("name: "+e2.name);
        }
        
    }
    public static void main(String[] args){
        employee e1=new employee();
        e1.name="Shiva";
        e1.salary=85000;
        employee e2= new employee();
        e2.name="Ram";
        e2.salary=30000;
        e1.displaydetails();
        e2.displaydetails();
        largest(e1,e2);
         if(e1.salary>e2.salary){
            System.out.println("higest salary: "+e1.salary);
            System.out.println("name: "+e1.name);

        }
        else{
            System.out.println("higest salary: "+e2.salary);
            System.out.println("name: "+e2.name);
        }

    }

    
}
