public class SalaryWorker extends Worker {

    private double annualSalary;

    public SalaryWorker(String firstName, String lastName, String ID,
                        String title, int YOB,
                        double hourlyPayRate, double annualSalary) {
        super(firstName, lastName, ID, title, YOB, hourlyPayRate);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52.0;
    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double weekly = calculateWeeklyPay(hoursWorked);
        System.out.printf(
                "%s | SALARY worker | weekly (1/52) = $%.2f%n",
                formalName(), weekly
        );
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + annualSalary;
    }

    @Override
    public String toJSON() {
        return super.toJSON().replace(" }",
                ", \"annualSalary\":" + annualSalary + " }");
    }

    @Override
    public String toXML() {
        return super.toXML().replace("</Person>",
                "<AnnualSalary>" + annualSalary +
                        "</AnnualSalary></Person>");
    }
}
