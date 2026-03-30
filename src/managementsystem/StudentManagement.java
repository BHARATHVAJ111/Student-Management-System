package managementsystem;

import java.util.Arrays;
import java.util.Scanner;

class Student
{
	
	
	private int id;
	private String Sname;
	private String marks;
	
	public Student(int id, String sname,String mark) {
		this.id = id;
		Sname = sname;
		this.marks = mark;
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
	String studentname;
	String studentmark;
	Student[] students;
	 
	public void studentData(Scanner obj)
	{
		System.out.println("How many student you have?");
		String c = obj.nextLine();
		int count = Integer.parseInt(c);
		students = new Student[count];
		
		
		for( int i=0;i<students.length;i++)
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
		try
		{
		 id = Integer.parseInt(studentid);
		}catch(NumberFormatException e)
		{
			System.out.println(e.getMessage());
		}
		
		for(Student data :students)
		{
			if(data.getId() == id)
			{
				System.out.println("Duplicate Entry..id");
			}
		}
		if(studentid.trim().isEmpty() || !studentid.matches("^[0-9]+$"))
		{
			System.out.println("Invalid id");
		}else
		{
			break;
		}
		}
		
		
		
		
		while(true)
		{
			int Lcount =0;
			int Dcount =0;
			int Ecount =0;
		System.out.println("Enter a five subject marks..");
		 studentmark = obj.nextLine();
		String mark[] = studentmark.split(",");
		
		if(mark.length!=5)
		{
			System.out.println("Must enter five subject marks....");
			continue;
		}
		
			for(String marks:mark)
			{
				if(marks.length() <=3)
				{
					Lcount ++;
				}
			}
			
			if(Lcount !=5)
			{
				System.out.println("Mark is invalid");
				continue;
			}
			
		
			
			
			if(Lcount == 5)
			{
				for(int k=0;k<mark.length;k++)
				{
					for(int j=0;j<mark[k].length();j++)
					{
						
						if(Character.isDigit(mark[k].charAt(j)))
						{
							Dcount ++;
			
						}else
						{
							Ecount ++;
						}
					}
				}
			}
			
			if(Ecount !=0)
			{
				System.out.println("Mark have letters please enter valid mark");
				
				
			}else
			{
				System.out.println("Student mark Store Succesfully..!");
				break;
			}
		
		
		
		}
		  students[i] = new Student(id,studentname,studentmark);
		
		}
		
		
	}
	
	public void display()
	{
		int nullCount=0;
		for(Student values :students)
		{
			if(values != null)
			{
			System.out.println("Student Id is :" + values.getId());
			System.out.println("Student Name is " + values.getSname());
			System.out.println("Student Marks is " + values.getMarks());
			}else
			{
			  nullCount ++;
			}
		}
		if(nullCount !=0)
		{
		System.out.println("No Student Data Found..");
		}
	}
	
	public void search(Scanner obj)
	{
		int nullCount =0;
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
			}else
			{
				nullCount ++;
			}
		}
		if(nullCount !=0)
		{
		System.out.println("No Student Data Found..");
		}
		
	}
	
	public void edit(Scanner obj)
	{
		System.out.println("Enter a Student id you want to edit");
		String Sid  = obj.nextLine();
		int id = Integer.parseInt(Sid);
		int nullCount =0;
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
			}else
			{
				nullCount ++;
			}
		}  
		if(nullCount !=0)
		{
		System.out.println("No Student data Found..");
		}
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
