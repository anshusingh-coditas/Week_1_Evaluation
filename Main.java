public class Main {
   
    public static void main(String[] args) {
        Employee emp=new Manager(50000,4,2,4);
        Employee emp1=new Intern(11000,27,4);
        Employee emp2=new developer(35000,9,5,5);

        emp.calculategrosssalary();
        emp1.calculategrosssalary();
        emp2.calculategrosssalary();



    }
}
    

