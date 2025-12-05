package patient;
import java.util.*;
public class mains {
	static Scanner sc=new Scanner(System.in);
	
	
	public static void menu() {
		System.out.println();
		System.out.println("1.Create a new Patient Record");
		System.out.println("2.display all patient record");
		System.out.println("3.Display particular patient Record");
		System.out.println("4.Update the Patient Record");
		System.out.println("5.Delete the particular record");
		System.out.println("6.exit");
		
	}
	
    public static void main(String[] args)
    {
    	patientservice service=new patientservice();
    	System.out.println("*****Welcome To Patient Management System*****");
    	boolean temp=true;
    	do {
    		menu();
    		System.out.println("enter your choice");
    		int choice=sc.nextInt();
    		
    		switch(choice)
    		{
    		case 1:
    		{
    			System.out.println("Add new patient Details");
    			service.addpatient();
    			break;
    		}
    		case 2:
    		{
    			System.out.println("Read all patient Details");
    			service.viewall();
    			break;
    		}
    		case 3:
    		{
    			System.out.println("Read particular Patient Details");
    			service.viewbynumber();
    			break;
    		}
    		case 4:
    		{
    			System.out.println("update patient Details");
    			service.update();
    			break;
    		}
    		case 5:
    		{
    			System.out.println("delete patient Details");
    			service.Delete();
    			break;
    		}
    		case 6:
    		{
    			System.out.println("Thanks You for Using patient Management System!");
    			
    			temp=false;
    			break;
    		}
    		default :
    		{
    			System.out.println("invalid input");
    		}
    		}
    		
    	}while(temp);
    }
}
