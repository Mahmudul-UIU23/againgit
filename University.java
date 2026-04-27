public class University implements Comparable<University> {
    private  String name;
    String address;
    private  int dateEstablished;
    private int numberOfDepartment;
    
    public University(String name, String address, int dateEstablished, int numberOfDepartment) {
        this.name = name;
        this.address = address;
        this.dateEstablished = dateEstablished;
        this.numberOfDepartment = numberOfDepartment;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getaddress() {
        return address;
    }
    public void setaddress(String address) {
        this.address = address;
    }
    public int getDateEstablished() {
        return dateEstablished;
    }
    public void setDateEstablished(int dateEstablished) {
        this.dateEstablished = dateEstablished;
    }
    public int getNumberOfDepartment() {
        return numberOfDepartment;
    }
    public void setNumberOfDepartment(int numberOfDepartment) {
        this.numberOfDepartment = numberOfDepartment;
    }
    @Override
    public String toString() {
        return "University [name=" + name + ", address=" + address + ", dateEstablished=" + dateEstablished
                + ", numberOfDepartment=" + numberOfDepartment + "]";
    }
    @Override
    public int compareTo(University o) {
        return o.dateEstablished - dateEstablished;
        
        

        
    }

    
   
    
}
