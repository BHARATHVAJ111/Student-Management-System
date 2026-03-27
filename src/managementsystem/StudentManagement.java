package managementsystem;

import java.util.Arrays;
import java.util.Scanner;

class Student
{
	
	
	private int id;
	private String Sname;
	private String marks;
	
	public Student(int id, String sname, String marks) {
		this.id = id;
		Sname = sname;
		this.marks = marks;
	}
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public String getSname() {
		return Sname;
	}
	public void setSname(String sname) {
		if(!sname.isEmpty())
		{
		Sname = sname;
		}else
		{
			System.out.println("Enter a name first....");
		}
	}
	public String getMarks() {
		return marks;
	}
	public void setMarks(String marks) {
		this.marks = marks;
	}
	
}

class StudentData
{
	String studentCount;
	String studentid;
	int id;
	int count =0;
	String studentname;
	String studentmark;
	Student[] students = new Student[1];
	
	public void studentData(Scanner obj)
	{
		
		
		for(int i=0;i<students.length;i++)
		{
			
			while(true)
			{
		System.out.println("Enter a Student name");
		 studentname = obj.nextLine();
		
		if(studentname.isEmpty() || !studentname.matches("^[a-zA-Z]+$"))
		{
			System.out.println("Invalid name");
		}
		else
		{
			break;
		}
			}
		
		while(true)
		{
		System.out.println("Enter a Student Id");
		 studentid = obj.nextLine();
		if(studentid.trim().isEmpty() || !studentid.matches("^[0-9]+$"))
		{
			System.out.println("Invalid id");
		}else
		{
			break;
		}
		}
		
		try
		{
		 id = Integer.parseInt(studentid);
		}catch(NumberFormatException e)
		{
			System.out.println(e.getMessage());
		}
		}
		
		while (true) {
		    int errorCount = 0; 
		    System.out.println("Enter five subject marks:");
		    String input = obj.nextLine();
		    String[] markarr = input.split(" ");

		   
		    if (markarr.length != 5) {
		        System.out.println("Please enter exactly 5 marks.");
		        continue;
		    }

		   
		    for (String mark : markarr) {
		   
		        for (int k = 0; k < mark.length(); k++) {
		            if (!Character.isDigit(mark.charAt(k))) {
		                errorCount++;
		                break; 
		            }
		        }
		        
		        
		        if (errorCount == 0) {
		            int val = Integer.parseInt(mark);
		            if (val < 0 || val > 100) {
		                System.out.println("❌ Mark " + val + " is invalid (Should be 0-100).");
		                errorCount++;
		            }
		        }
		    }

		   
		    if (errorCount != 0) {
		        System.out.println("Total errors found: " + errorCount + ". Try again!");
		        
		    } else {
		    	 Student students = new Student(id,studentname,studentmark);
		        System.out.println("All marks are stored successfully..");
		        break;
		    }
		    
		   
		}
		
		
	}
	
	public void display()
	{
		
		for(Student values :students)
		{
			if(values != null)
			{
			System.out.println("Student Id is :" + values.getId());
			System.out.println("Student Name is " + values.getSname());
			System.out.println("Student Marks is " + values.getMarks());
			}
		}
		System.out.println("No Student Data Found..");
	}
	
	public void search(Scanner obj)
	{
		System.out.println("Enter a Student id");
		String Sid = obj.nextLine();
		int id = Integer.parseInt(Sid);
		for(Student values:students)
		{
			if(values != null && values.getId() == id )
			{
				System.out.println("Student id is :" + values.getId());
				System.out.println("Student Name is :" + values.getSname());
				System.out.println("Student Marks is :" + values.getMarks());
			}
		}
		System.out.println("No Student Data Found..");
		
	}
	
	public void edit(Scanner obj)
	{
		System.out.println("Enter a Student id you want to edit");
		String Sid  = obj.nextLine();
		int id = Integer.parseInt(Sid);
		for(Student values:students)
		{
			if( values != null && values.getId() == id)
			{
				System.out.println("Student id is :" + values.getId()+" Enter a new id..");
				int Nid = obj.nextInt();
			    values.setId(Nid);
				System.out.println("Student Name is :" + values.getSname()+" Enter a new name...");
				obj.nextLine();
				String name =obj.nextLine();
				values.setSname(name);
				System.out.println("Student Marks is :" + values.getMarks() + "Enter a new marks....");
				String marks = obj.nextLine();
				values.setMarks(marks);
			    System.out.println("Edit Success...");
			}
		}  
		System.out.println("No Student data Found..");
	}
	
}

public class StudentManagement {
  public static void main(String[] args) {
	  
	 
	     
	StudentData dataEntry = new StudentData();
	Scanner obj = new Scanner(System.in);
	 while(true)
	    {
    System.out.println("Enter Your Choice...");
    System.out.println("\n 1.Add \n 2.View \n 3.Search \n 4.Edit \n 5.Exit");
    String choice = obj.nextLine().toLowerCase();
    
   
    switch(choice)
    {	
    case "add":
    	{	
    		dataEntry.studentData(obj);
    	}break;
    	
    case "view":
    {
    	dataEntry.display();
    }break;
    
    case "search":
    {
    	dataEntry.search(obj);
    }break;
    case "edit":
    {
    	dataEntry.edit(obj);
    	
    }break;
    case "exit":
    {
    	return;
    }
   
    default:System.out.println("Invalid values");

    }
   
    }
	 
	 
	 
	 
	 
	 }
  
}
