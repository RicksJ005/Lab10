/**
 * This class creates adjunct employees and calculates salary and returns their info with help from the parent classes.
 *
 * @author Jacob Ricketts
 * @since 12/6/2026
 * @version 1.0
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * Constructor to create an adjunct person
     */
    public Adjunct(String name, int year, String id, double hours, double hrRate){
        super(name, year, id);
        this.hrRate = hrRate;
        this.hours = hours;
    }
    
    /**
     * Returns employee info and hours, hourly rate and salary
     * 
     * @return the employees information from the parent classes and their hourly rate, hours, and salary
     */
    public String toString(){
        return super.toString() + String.format(java.util.Locale.US, "%nHours: %s, Hourly Rate: %,.2f, Salary: $%,.2f", hours, hrRate, getSalary());
    }
    
    /**
     * Returner for the salary which multiplies the hours and hourly rate
     * 
     * @return the persons salary based off hours and hourly rate.
     */
    public double getSalary(){
        return hours * hrRate;
    }
    
    
    /**
     * Returner for the hours
     * 
     * @return how many hours they worked
     */
    public double getHours(){
        return hours;
    }
    
    /**
     * Setter for the hours
     * 
     * @param hours how many hours they worked
     */
    public void setHours(double hours) {
        this.hours = hours;
    }
    
    /**
     * Returns the hourly rate of pay
     * 
     * @return their pay rate per hour
     */
    public double getHrRate(){
        return hrRate;
    }
    
    /**
     * Sets their hourly rate of pay
     * 
     * @param hrRate how much money they are paid 
     */
    public void setHrRate(double hrRate){
        this.hrRate = hrRate;
    }


}