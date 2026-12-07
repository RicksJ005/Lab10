/**
 * This class is the person class, which creates a person. The Employee class inherits from it.
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/6/2026
 */
public class Person
{
    public static final int CURRENT_YEAR = 2026;
    private String name;
    

    /**
     * Constructor for the Person's class
     */
    public Person()
    {
        name = "No name yet";
    }
    
    /**
     * Constructor to create a person and set their name
     * @param name the persons name
     */
    public Person(String name) {
        this.name = name;
    }
    
    /**
     * Setter for the person's name
     * 
     * @param name the person's name to be inputted
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Returner for the person's name
     * @return the person's name
     */
    public String getName(){
        return name;
    }
    
    /** 
     * Returns the persons name
     * 
     * @return the person's name
     */
    public String toString() {
        return("Name: " + name);
    }

}