public class PublicUniversity extends University {
    private  int numberOfHalls;
    private  Boolean politicsAllowed;
    public PublicUniversity(String name, String address, int dateEstablished, int numberOfDepartment, int numberOfHalls,
            Boolean politicsAllowed) {
        super(name, address, dateEstablished, numberOfDepartment);
        this.numberOfHalls = numberOfHalls;
        this.politicsAllowed = politicsAllowed;
    }
    public int getNumberOfHalls() {
        return numberOfHalls;
    }
    public void setNumberOfHalls(int numberOfHalls) {
        this.numberOfHalls = numberOfHalls;
    }
   
    public Boolean getPoliticsAllowed() {
        return politicsAllowed;
    }
    public void setPoliticsAllowed(Boolean politicsAllowed) {
        this.politicsAllowed = politicsAllowed;
    }
    @Override
    public String toString() {
        return  "public" + super.toString()+ ",PublicUniversity [numberOfHalls=" + numberOfHalls + ", politicsAllowed=" + politicsAllowed + "]";
    }
    
    

    
    

    
    
}
