public class Worker extends Person {

    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID,
                  String title, int YOB, double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyPayRate;
        }
        double overtime = hoursWorked - 40;
        return (40 * hourlyPayRate) + (overtime * hourlyPayRate * 1.5);
    }

    public void displayWeeklyPay(double hoursWorked) {
        double regularPay = Math.min(40, hoursWorked) * hourlyPayRate;
        double overtimeHours = Math.max(0, hoursWorked - 40);
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;
        double total = regularPay + overtimePay;

        System.out.printf(
                "%s | reg 40 hrs = $%.2f | ot %.1f hrs = $%.2f | total = $%.2f%n",
                formalName(), regularPay, overtimeHours, overtimePay, total
        );
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + hourlyPayRate;
    }

    @Override
    public String toJSON() {
        return super.toJSON().replace(" }",
                ", \"hourlyPayRate\":" + hourlyPayRate + " }");
    }

    @Override
    public String toXML() {
        return super.toXML().replace("</Person>",
                "<HourlyPayRate>" + hourlyPayRate +
                        "</HourlyPayRate></Person>");
    }
}
