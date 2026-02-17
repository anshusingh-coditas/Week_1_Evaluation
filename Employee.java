abstract class Employee{
    int basesalary;
    int attendancedays;
    int rating;

    static final double pf_perc=0.12;

    Employee(int basesalary, int attendancedays,int rating){
        this.basesalary=basesalary;
        this.attendancedays=attendancedays;
        this.rating=rating;
    }
     // Attendance deduc for all employees(Common for all)
     double Attendancededuction(){
        double Dailysalary=basesalary/30;
        int absentdays=30-attendancedays;
        return absentdays*Dailysalary;
        
    }

    //BONUS PERFORMANCE CALCULATION
    double BonusCalculation(double grossalary){
        
        double bonuspercent=0;
        switch(rating){
            case 1:
                bonuspercent=0.0;
                break;
            case 2:
                bonuspercent=0.05;
                break;
            case 3:
                bonuspercent=0.10;
                break;
            case 4:
                bonuspercent=0.15;
                break;
            case 5:
                bonuspercent=0.20;
                break;
            }
            return grossalary * bonuspercent;

    }

    //pf calculation
    double pfcalculation(){
        return basesalary*pf_perc;
    }
    
    //calculate tax
    double calculatetax(double taxableincome){
        double tax_rate;

        if (taxableincome <= 50000) {
            tax_rate = 0.05;
        } 
        else if (taxableincome <= 100000) {
        tax_rate = 0.10;
        } 
        else if (taxableincome <= 150000) {
        tax_rate = 0.15;
        } 
        else {
        tax_rate = 0.20;
        }
        return taxableincome * tax_rate;
}
    


    //method to calculate gross salary
    abstract void calculategrosssalary();
}

class developer extends Employee{
    int overtimehours;

    developer(int basesalary,int overtimehours,int attendancedays,int rating){
        super(basesalary,attendancedays,rating);
        this.overtimehours=overtimehours;
        
    }
    void calculategrosssalary(){
        double grsalary = basesalary + (overtimehours * 500);
        grsalary=grsalary-Attendancededuction();
        double bonus=BonusCalculation(grsalary);
        double taxableincome=bonus+grsalary;
        double tax=calculatetax(taxableincome);
        double pf = pfcalculation();
        double netSalary = grsalary + bonus - tax - pf;
        System.out.println("Net Salary of Developer is "+" " + netSalary);
        }
}

class Manager extends Employee{
    int teamsize;
    Manager(int basesalary,int teamsize,int attendancedays,int rating){
        super(basesalary,attendancedays,rating);
        this.teamsize=teamsize;
        
    }

    void calculategrosssalary(){
        double grsalary=basesalary + (teamsize *1000);
        grsalary=grsalary-Attendancededuction();
        double bonus=BonusCalculation(grsalary);
        double taxableincome=bonus+grsalary;
        double tax=calculatetax(taxableincome);
        double pf = pfcalculation();
        double netSalary = grsalary + bonus - tax - pf ;
        System.out.println("Net Salary of Manager is "+" " + netSalary);
    }
}

class Intern extends Employee{
    
    Intern(int basesalary,int attendancedays,int rating){
        super(basesalary,attendancedays,rating);
    }

    void calculategrosssalary(){
        double Attendancepercent=(attendancedays/30.0) *100;
        if (Attendancepercent < 70){
            double grsalary = (int) (basesalary - (basesalary * 0.20));
            grsalary=grsalary-Attendancededuction();
            double bonus=BonusCalculation(grsalary);
            double taxableincome=bonus+grsalary;
            double tax=calculatetax(taxableincome);
            double pf = pfcalculation();
            double netSalary = grsalary + bonus - tax - pf;
            System.out.println("Net Salary of intern is "+" " + netSalary);
        }
        else{
            double grsalary=basesalary;
            grsalary=grsalary-Attendancededuction();
            double bonus=BonusCalculation(grsalary);
            double taxableincome=bonus+grsalary;
            double tax=calculatetax(taxableincome);
            double pf = pfcalculation();
            double netSalary = grsalary + bonus - tax - pf;
            System.out.println("Net Salary of Manager is "+" " + netSalary);
        }


        }

    }


    


   


    
