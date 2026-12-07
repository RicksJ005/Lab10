/**
 * This class creates a fulltime employee, and their salary can be set, and returns the information about them with help from parent classes
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/6/2026
 */
public class FullTime extends Employee
{
    private double salary;
    
    /**
     * Constructor for the fulltime employee
     * 
     * @param name the persons name
     * @param year the year they started working
     * @param string their Employee id
     * @param salary their salary
     */
    public FullTime(String name, int year, String id, double salary){
        super(name, year, id);
        this.salary = salary;
    }
    
    /**
     * Default constructor for the full time employee, sets their salary as 0
     */
    public FullTime(){
        super();
        salary = 0.0;
    }
    
    /**
     * Returner for the salary
     * 
     * @return the person's salary
     */
    public double getSalary(){
        return salary;
    }
    
    
    /**
     * Setter for the person's salary
     * 
     * @param salary the person's salary
     */
    public void setSalary(double salary){
        this.salary = salary;
    }
    
    /**
     * Returner for the person's information and salary
     * 
     * @return the employee's information, and their salary
     */
    public String toString(){
        return super.toString() + String.format(java.util.Locale.US, "%nSalary: $%,.2f", salary);
    }

}