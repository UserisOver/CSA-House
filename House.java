public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int numBedrooms;
    private int footage;
    //create a default constructor
    public House() 
    {
        address = "1234 example address";
        forSale = true;
        numBedrooms = 3;
        footage = 1500;
    }

    //create a constructor
    public House(String address, boolean forSale, int numBedrooms, int footage)
    {
        this.address = address;
        this.forSale = forSale;
        this.numBedrooms = numBedrooms;
        this.footage = footage;
    }
    //create 4 accessors/"Getters"
    public String getAddress()
    {
        return address;
    }

    public boolean getForSale()
    {
        return forSale;
    }

    public int getNumBedrooms()
    {
        return numBedrooms;
    }

    public int getFootage()
    {
        return footage;
    }
    //create 4 mutators/"Setters"
    public void setAddress(String newAddress)
    {
        if (newAddress != null && !newAddress.isBlank())
        {
            address = newAddress;
        }
    }

    public void setForSale(boolean newStatus)
    {
            forSale = newStatus;
    }

    public void setNumBedrooms(int newRooms)
    {
        if (newRooms != 0)
        {
            numBedrooms = newRooms;
        }
    }

    public void setFootage(int newFootage)
    {
        if (newFootage != 0)
        {
            footage = newFootage;
        }
    }

    //create a toString method
    public String toString()
    {
        return "Footage: " + footage + " Number of Bedrooms " + numBedrooms + " For sale: " + forSale + " Address: " + address;
    }
    //create a .equals method

    public boolean equals(House other)
    {
        return other != null && numBedrooms == other.getNumBedrooms() && forSale == other.getForSale() && footage == other.getFootage() && address.equals(other.getAddress());
    }

    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
   public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
   {
        int possibleShowings = showingMinutes / 60;
        return possibleShowings;
   }
}