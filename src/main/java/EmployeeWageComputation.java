
public class EmployeeWageComputation {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // WAGES
        int WAGE_PER_HOUR  = 20 ;

        // WORKING HOURS

        int FULL_DAY = 8 ;
        int HALF_DAY = 4;

        // CONSTANTS
        int IS_PRESENT = 1;

        // RANDOM ATTENDANCE
        double randomValue = Math.random();

        int employeeCheck = (int) (randomValue * 2);

        // CHECK ATTENDANCE
        if (employeeCheck == IS_PRESENT) {

            System.out.println("Employee is Present");
            int wage = WAGE_PER_HOUR * FULL_DAY;
            System.out.println("wage : " + wage);
        } else {

            System.out.println("Employee is Absent");

        }
    }
}