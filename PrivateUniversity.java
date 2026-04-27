public class PrivateUniversity extends University {
    private  boolean ugcApprovrd;
    private  int numberOfTrusteeMember;
    public PrivateUniversity(String name, String address, int dateEstablished, int numberOfDepartment,
            boolean ugcApprovrd, int numberOfTrusteeMember) {
        super(name, address, dateEstablished, numberOfDepartment);
        this.ugcApprovrd = ugcApprovrd;
        this.numberOfTrusteeMember = numberOfTrusteeMember;
    }
    public boolean getUgcApprovrd() {
        return ugcApprovrd;
    }
    public void setUgcApprovrd(boolean ugcApprovrd) {
        this.ugcApprovrd = ugcApprovrd;
    }
    public int getNumberOfTrusteeMember() {
        return numberOfTrusteeMember;
    }
    public void setNumberOfTrusteeMember(int numberOfTrusteeMember) {
        this.numberOfTrusteeMember = numberOfTrusteeMember;
    }
    @Override
    public String toString() {
        return "Private" + super.toString()+",PrivateUniversity [ugcApprovrd=" + ugcApprovrd + ", numberOfTrusteeMember=" + numberOfTrusteeMember
                + "]";
    }
    

    

   
    
}
