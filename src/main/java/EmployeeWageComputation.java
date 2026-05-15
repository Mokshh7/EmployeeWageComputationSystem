public class EmployeeWageComputation {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // CONSTANTS
        final int WAGE_PER_HOUR = 20;

        final int FULL_TIME = 1;
        final int PART_TIME = 2;

        final int FULL_DAY_HOURS = 8;
        final int PART_TIME_HOURS = 4;

        final int WORKING_DAYS_PER_MONTH = 20;

        int totalMonthlyWage = 0;

        // LOOP FOR 20 DAYS
        for (int day = 1; day <= WORKING_DAYS_PER_MONTH; day++) {

            System.out.println("\nDay : " + day);

            // RANDOM EMPLOYEE CHECK
            int employeeCheck = (int)(Math.random() * 3);

            int workingHours = 0;

            // SWITCH CASE
            switch (employeeCheck) {

                case FULL_TIME:

                    System.out.println("Employee is Full Time");

                    workingHours = FULL_DAY_HOURS;

                    break;

                case PART_TIME:

                    System.out.println("Employee is Part Time");

                    workingHours = PART_TIME_HOURS;

                    break;

                default:

                    System.out.println("Employee is Absent");
            }

            // DAILY WAGE
            int dailyWage = workingHours * WAGE_PER_HOUR;

            System.out.println("Daily Wage : " + dailyWage);

            // ADD TO MONTHLY WAGE
            totalMonthlyWage = totalMonthlyWage + dailyWage;
        }

        // FINAL OUTPUT
        System.out.println("\nTotal Monthly Wage : " + totalMonthlyWage);
    }
}