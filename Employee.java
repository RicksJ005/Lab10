/**
 * This class creates an employee and is the child of the person class.
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/6/2026
 */
public class Employee extends Person
{
    private int hireYear;
    private String idNum;

    /**
     * Default constructor for the employee, sets their hireYear as 0 and gives them on Onboarding idnumber
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
        
    }
    
    /**
     * Constructor for the employee
     * 
     * @param name the employee's name
     * @param hireYear the employees year of being hired
     * @param idNum the employee's id number
     */
    public Employee(String name, int hireYear, String idNum) {
        super.setName(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }
    
    /**
     * Method that compares two employees and sees whether they are equal or not
     * 
     * @return true or false value of whether the objects are the same
     */
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o!= null && getClass()==o.getClass()){
            Employee copy = (Employee)o;
            if (idNum.equalsIgnoreCase(copy.idNum)) {
                isEqual = true; 
            }
        }
        return isEqual;
    }
    
    /**
     * Returner for the persons years of working (service years)
     * 
     * @return the service years calculated by taking the current year - their hiring year
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }
    
    /**
     * Setter for the employee's hire year
     * 
     * @param hireYear the year they got hired
     */
    public void hireDate(int hireYear){
        this.hireYear = hireYear;
    }
    
    /**
     * Returner for the year the employee got hired
     * 
     * @return the year the person got hired
     */
    public int returnhireDate(){
        return hireYear;
    }
    
    /**
     * Setter for the year the employee got hired
     * 
     * @return the empolyee got hired
     */
    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }
    
    /**
     * Setter for the employee's id number
     * 
     * @return employees ID number
     */
    public void setIdNum(String idNum){
        this.idNum = idNum;
    }
    
    /**
     * Returner for the employee's id number
     * 
     * @return the employee's id number
     */
    public String returnIdNum(){
        return idNum;
    }
    
    /**
     * This method returns the employees information and name.
     * 
     * @return The empolyees name using the parent class, and their ID number, year hired, years of service.
     */
    public String toString(){
        return super.toString() + String.format(java.util.Locale.US, "%nID Number: %s%nYear Hired: %d, Years Of Service: %d", idNum, hireYear, getServiceYears());
    }
}