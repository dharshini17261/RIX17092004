package patient;
import java.util.*;
public class patientservice {
	static Scanner sc=new Scanner(System.in);
	List <patient> patientlist=new LinkedList<patient>();
	public patientservice()
	{
		patient p1=new patient(101,"john doe",45,"male","diabetes","15-11-1025");
		patient p2=new patient(102,"Alice",30,"Female","Fever","14-11-2025");
		patientlist.add(p1);
		patientlist.add(p2);
	}
	public void addpatient()
	{
		System.out.println("enter the patientId: ");
		int patientid=sc.nextInt();
		System.out.println("enter the patient name: ");
		String name=sc.next();
		System.out.println("enter the patient age: ");
		int age=sc.nextInt();
		System.out.println("enter the patient Gender");
		String gender=sc.next();
		System.out.println("enter the patient diseases");
		String disease=sc.next();
		System.out.println("enter the admission date");
		System.out.println("DD-MM-YYY in this format");
		String admissiondate=sc.next();
		patient list=new patient(patientid,name,age,gender,disease,admissiondate);
		patientlist.add(list);
		System.out.println("\nPatient Added Successfully!\n\n");
		System.out.println("new patient record"+list);
	System.out.println("updated records");
	    viewall();
		
		}
	public void viewall()
	{
		for(patient p:patientlist)
		{
			System.out.println(p);
		}
	}
	
	public void viewbynumber()
	{
		boolean found=false;
		System.out.println("enter the patient ID: ");
		int patientId=sc.nextInt();
		for(patient p:patientlist)
		{
			if(p.getPatientid()==patientId)
			{
				System.out.println("patient found");
				System.out.println(p);
				found=true;
			}
		}
		if(!found)
		{
			System.out.println("\n Input is invalid \n no patient is there for this Id"+patientId);	
		}
		
	}
	public void update()
	{
		boolean found=false;
		
		System.out.println("enter the patient ID: ");
		int patientId=sc.nextInt();
		for(patient p:patientlist)
		{
			if(p.getPatientid()==patientId)
			{
				
				System.out.println("\n\n this is the patient record ");
				System.out.println(p);
				
				System.out.println("\n enter new patient name: ");
				String name=sc.next();
				p.setName(name);
				
				System.out.println("enter the patient age: ");
				int age=sc.nextInt();
				p.setAge(age);
				System.out.println("enter the patient Gender");
				String gender=sc.next();
				p.setGender(gender);
				System.out.println("enter the patient diseases");
				String disease=sc.next();
				p.setDisease(disease);
				System.out.println("enter the admission date");
				System.out.println("DD-MM-YYY in this format");
				String admissiondate=sc.next();
				p.setAdmissionDate(admissiondate);
				
				System.out.println("updated Successfully!");
				
				viewall();
				found=true;
			}
		}
		
		
		if(!found)
		{
			System.out.println("\n Input is invalid \n no patient is there for this Id"+patientId);	
		}
		
	}			
		
	public void Delete()
	{
		boolean found=false;
		
		System.out.print("enter the patient ID: ");
		int patientId=sc.nextInt();
		patient patientdelete=null;
		for(patient p:patientlist)
		{
			if(p.getPatientid()==patientId)
			{
				patientdelete=p;
				found=true;
			}
		}
		if(!found)
		{
			System.out.println("\n Input is invalid \n no patient is there for this Id"+patientId);	
		}
		else
		{
			patientlist.remove(patientdelete);
			System.out.println("Patient Deleted Sucessfully\n\n");
			viewall();
			
		}
		
	}
	
	
	

}
