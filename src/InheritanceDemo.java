import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {

        ArrayList<Worker> staff = new ArrayList<>();

        staff.add(new Worker("alice","smith","W001","Ms",1999, 22.50));
        staff.add(new Worker("bob","jones","W002","Mr",1998, 25.00));
        staff.add(new Worker("carla","reed","W003","Dr",1995, 28.00));

        staff.add(new SalaryWorker("dan","ray","S001","Mr",1990, 0, 78000));
        staff.add(new SalaryWorker("erin","wu","S002","Ms",1997, 0, 90000));
        staff.add(new SalaryWorker("frank","lopez","S003","Prof",1985, 0, 110000));

        double[] weeks = {40, 50, 40};

        for (int i = 0; i < weeks.length; i++) {
            System.out.println("\n=== week " + (i+1) +
                    " (" + weeks[i] + " hrs) ===");
            for (Worker w : staff) {
                w.displayWeeklyPay(weeks[i]);
            }
        }
    }
}
