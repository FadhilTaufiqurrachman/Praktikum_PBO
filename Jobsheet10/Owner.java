package Jobsheet10;

public class Owner {
    public void pay(Payable p) {
        System.out.println("Total Payment = " + p.getPaymentAmount());
        if (p instanceof ElectricityBill) {
            ElectricityBill eb = (ElectricityBill) p;
            System.out.println("" + eb.getBillInfo());
        } else if (p instanceof PermanentEmployee) {
            PermanentEmployee pe = (PermanentEmployee) p;
            System.out.println("" + pe.getEmployeeInfo());
        }
    }

    public void showMyEmployee(Employee e) {
        System.out.println("" + e.getEmployeeInfo());
        if (e instanceof PermanentEmployee) {
            System.out.println("You have to pay Her/Him Monthly!!!");
        } else if (e instanceof InternshipEmployee) {
            System.out.println("No Need To Pay Him/Her :)");
        }
    }
}