import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class universitySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<University> universities = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            System.out.println("Enter details for Public University " + i);
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();
            System.out.print("Date Established (Year): ");
            int year = scanner.nextInt();
            System.out.print("Number of Departments: ");
            int departments = scanner.nextInt();
            System.out.print("Number of Halls: ");
            int halls = scanner.nextInt();
            System.out.print("Politics Allowed (true/false): ");
            boolean politics = scanner.nextBoolean();
            scanner.nextLine(); 

            universities.add(new PublicUniversity(name, address, year, departments, halls, politics));
        }
        //universities.add(new PublicUniversity( "DU","dhaka",1923,12,05,false));
        //universities.add(new PublicUniversity( "CU","Chattogram",1950,10,9,false));
        //universities.add(new PublicUniversity( "RU","Rajshahi",1960,8,06,true));
        for (int i = 1; i <= 3; i++) {
            System.out.println("Enter details for Private University " + i);
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();
            System.out.print("Date Established (Year): ");
            int year = scanner.nextInt();
            System.out.print("Number of Departments: ");
            int departments = scanner.nextInt();
            System.out.print("UGC Approved (true/false): ");
            boolean ugcApproved = scanner.nextBoolean();
            System.out.print("Number of Trustee Members: ");
            int trusteeMembers = scanner.nextInt();
            scanner.nextLine(); 

            universities.add(new PrivateUniversity(name, address, year, departments, ugcApproved, trusteeMembers));
        }


        //universities.add(new PrivateUniversity( "UIU","Madani Avenue",2001,10,true,05));
        //universities.add(new PrivateUniversity( "NSU","Bashundhara",1999,11,true,06));
        //universities.add(new PrivateUniversity( "Bracu","Badda",1993,15,true,05));
         

        Collections.sort(universities);



        System.out.println("UGC Approved Universities:");
        for (University uni : universities) {
            if (uni instanceof PrivateUniversity && ((PrivateUniversity) uni).getUgcApprovrd()) {
                System.out.println(uni);
            }
        }
        System.out.println("\nUniversities where politics are not allowed:");
        for (University uni : universities) {
            if (uni instanceof PublicUniversity && !((PublicUniversity) uni). getPoliticsAllowed()) {
                System.out.println(uni);
            }
        }
          System.out.println("\nEnter an address to find universities:");
          String address = scanner.nextLine();
          System.out.println("\nUniversities at the address \"" + address + "\":");
          for (University uni : universities) {
              if (uni.address.equals(address)) {
                  System.out.println(uni);
              }
          }

        System.out.println("\nDetails of all universities:");
        for (University uni : universities) {
            System.out.println(uni);
        }

        scanner.close();
        
    }
    
}
