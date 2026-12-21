class Employee_paramaterialized{
    String name;
    int salary;
    int age;
    Employee_paramaterialized(String n,int a,int s){
        name =n;
        age = a;
        salary=s;
    }
    void display(){
        System.out.println("Employee Name: "+ name);
        System.out.println("Employee Age: "+age);
         System.out.println("Employee Salary: "+salary);
    }
    public static void main(String[] args) {
        Employee_paramaterialized s1 = new Employee_paramaterialized("ABC",21,45000);
        Employee_paramaterialized s2 = new Employee_paramaterialized("XYZ",20,35000);
        s1.display();
        s2.display();
    }
}
