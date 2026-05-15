
public class EmployeeWageComputation {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");


        // CONSTANTS
        int IS_PRESENT = 1;
        int WAGE_PER_HOUR  = 20 ;
        int FULL_DAY = 8 ;
        int HALF_DAY = 4;
        int FULL_TIME = 1;
        int PART_TIME = 2;

        // RANDOM ATTENDANCE
        double randomValue = Math.random();

        // RANDOM EMPLOYEE CHECK
        int employeeCheck = (int)(Math.random() * 3);

        int workingHours = 0;

        // CHECK EMPLOYEE TYPE
        if (employeeCheck == FULL_TIME) {

            System.out.println("Employee is Full Time");

            workingHours = FULL_DAY;

        } else if (employeeCheck == PART_TIME) {

            System.out.println("Employee is Part Time");

            workingHours = PART_TIME;

        } else {

            System.out.println("Employee is Absent");

        }

        // CALCULATE WAGE
        int dailyWage = workingHours * WAGE_PER_HOUR;

        System.out.println("Daily Wage : " + dailyWage);
    }
}