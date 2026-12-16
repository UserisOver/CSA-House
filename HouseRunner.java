/*  Name: Bryce Mays
    Assignment: House Project Midterm
    Date: 12/14/2026
 */

public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House house1 = new House();
        House house2 = new House("431 Midwood Way", true, 5, 3000);
        House house3 = new House("8788 Cronic Bliss Drive", true, 2, 1300);


        //compare two houses to each other and print the result
        System.out.println(house1.equals(house2));
        //print one of the houses' instance variables
        System.out.println(house3.getAddress());
        //change an instance variable for one of the houses
        house1.setFootage(752);
        
        //print one of the houses' descriptions
        System.out.println(house2);
    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/