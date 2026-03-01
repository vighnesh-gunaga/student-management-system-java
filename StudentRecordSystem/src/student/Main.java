package student;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;


public class Main {
	public static void saveToFile(ArrayList<Student> studentList) {
	    try {
	        BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"));

	        writer.write("--------------------------------------------------------------------------------------------------------");
	        writer.newLine();

	        writer.write(String.format("%-12s %-10s %-10s %-20s %-12s %-4s %-6s %-4s %-8s %-6s %-12s",
	                "USN","FirstName","LastName","Email","Phone","Age","Gender","Sem","Dept","CGPA","Date"));
	        writer.newLine();

	        writer.write("--------------------------------------------------------------------------------------------------------");
	        writer.newLine();

	        for(Student std : studentList) {
	            writer.write(String.format("%-12s %-10s %-10s %-20s %-12s %-4d %-6s %-4d %-8s %-6.2f %-12s",
	                    std.getUsn(),
	                    std.getFirstName(),
	                    std.getLastName(),
	                    std.getEmail(),
	                    std.getPhoneNumber(),
	                    std.getAge(),
	                    std.getGender(),
	                    std.getSem(),
	                    std.getDepartment(),
	                    std.getGpa(),
	                    std.getAdmissionDate()
	            ));
	            writer.newLine();
	        }

	        writer.write("--------------------------------------------------------------------------------------------------------");
	        writer.close();

	        System.out.println("Data saved in table format successfully!");

	    } catch(IOException e) {
	        System.out.println("Error saving file!");
	        e.printStackTrace();
	    }
	}
	public static boolean isValidPhoneNumber(String phno)
	{
		String phoneRegex = "^[6-9]\\d{9}$";
		return phno.matches(phoneRegex);
		
	}
	public static boolean isValidEmail(String email) {
	    String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
	    return email.matches(emailRegex);
	}
	public static boolean isValidAge(int age)
	{
		return age>=17 && age<=30;
	}
	public static boolean isValidCgpa(double cgpa)
	{
		return cgpa>=0 && cgpa<=10;
	}
	public static void main(String[] args)
	{
		ArrayList<Student> student = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int choice;
		while(true)
		{
			System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
			System.out.println("1. Add New Student");
			System.out.println("2. Update Student Details");
			System.out.println("3. Delete Student");
			System.out.println("4. View Student By ID");
			System.out.println("5. View All Students");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			switch(choice)
			{
			case 1 :System.out.print("Enter the number of student : ");
					int n = sc.nextInt();
					sc.nextLine();
					for(int i=0;i<n;i++)
					{
						System.out.println("Enter the Details of Student : "+(i+1));
						System.out.println("Enter Student USN: ");
						String usn = sc.nextLine();
						boolean idexists = false;
						for(Student std : student)
						{
							if(std.getUsn().equalsIgnoreCase(usn))
							{
								idexists = true;
								break;
							}
						}
						if(idexists)
						{
							System.out.println("Student us already exists.Try again");
							i--;
						}
						System.out.println("Enter Student First-Name :");
						String firstname = sc.nextLine();
						System.out.println("Enter Student Last-Name :");
						String lastname = sc.nextLine();
						String email;
						while(true) {
						    System.out.println("Enter Student Email :");
						    email = sc.nextLine();

						    if(isValidEmail(email)) {
						        break;
						    } else {
						        System.out.println("Invalid Email Format! Try Again.");
						    }
						}
						String phno;
						while(true)
						{
							System.out.println("Enter Student PhoneNumber :");
							phno = sc.nextLine();
							if(isValidPhoneNumber(phno))
							{
								break;
							}
							else
							{
								System.out.println("Invalid Phno format! Try Again.");
							}
						}
						int age;
						while(true)
						{
							System.out.println("Enter Student Age");
							age = sc.nextInt();
							sc.nextLine();
							if(isValidAge(age))
							{
								break;
							}
							else
							{
								System.out.println("Invalid Age! Age must be between 17 and 30.");
							}
						}
						System.out.println("Select Student Gender");
						System.out.println("1. Male");
						System.out.println("2. Female");

						int choicegender = sc.nextInt();
						sc.nextLine();
						String gender = (choicegender == 1) ? "Male" : "Female";
						System.out.println("Selected Gender: " + gender);
						System.out.println("Enter Student Semester :");
						int sem = sc.nextInt();
						sc.nextLine();
						System.out.println("Enter Student Department");
						String dept = sc.nextLine();
						double cgpa;
						while(true)
						{
							System.out.println("Enter Student Cgpa :");
							cgpa = sc.nextDouble();
							sc.nextLine();
							if(isValidCgpa(cgpa))
							{
								break;
							}
							else
							{
								System.out.println("Invalid CGPA! Cgpa must be between 0 to 10.");
							}
						}
						System.out.println("Enter Admission Date :");
						String admission = sc.nextLine();
						Student std = new Student(usn,firstname,lastname,email,phno,age,gender,sem,dept,cgpa,admission);
						student.add(std);
						System.out.println();
					}
					System.out.println("Students added Successfully\n");
					saveToFile(student);
					break;
			case 2: System.out.println("Update Student by USN");
					System.out.println("Enter USN to Update");
					String usn = sc.nextLine();
					boolean found = false;
					for(Student std : student)
					{
						if(std.getUsn().equalsIgnoreCase(usn))
						{
							System.out.println("Enter the Details of Student for update: ");
							System.out.println("Enter Student USN: ");
							String usn1 = sc.nextLine();
							System.out.println("Enter Student First-Name :");
							String firstname = sc.nextLine();
							System.out.println("Enter Student Last-Name :");
							String lastname = sc.nextLine();
							String email;
							while(true) {
							    System.out.println("Enter Student Email :");
							    email = sc.nextLine();

							    if(isValidEmail(email)) {
							        break;
							    } else {
							        System.out.println("Invalid Email Format! Try Again.");
							    }
							}
							String phno;
							while(true)
							{
								System.out.println("Enter Student PhoneNumber :");
								phno = sc.nextLine();
								if(isValidPhoneNumber(phno))
								{
									break;
								}
								else
								{
									System.out.println("Invalid Phno format! Try Again.");
								}
							}
							int age;
							while(true)
							{
								System.out.println("Enter Student Age");
								age = sc.nextInt();
								sc.nextLine();
								if(isValidAge(age))
								{
									break;
								}
								else
								{
									System.out.println("Invalid Age! Age must be between 17 and 30.");
								}
							}
							System.out.println("Select Student Gender");
							System.out.println("1. Male");
							System.out.println("2. Female");

							int choicegender = sc.nextInt();
							sc.nextLine();
							String gender = (choicegender == 1) ? "Male" : "Female";
							System.out.println("Selected Gender: " + gender);
							System.out.println("Enter Student semester :");
							int sem = sc.nextInt();
							sc.nextLine();
							System.out.println("Enter Student Department");
							String dept = sc.nextLine();
							double cgpa;
							while(true)
							{
								System.out.println("Enter Student Cgpa :");
								cgpa = sc.nextDouble();
								sc.nextLine();
								if(isValidCgpa(cgpa))
								{
									break;
								}
								else
								{
									System.out.println("Invalid CGPA! Cgpa must be between 0 to 10.");
								}
							}
							sc.nextLine();
							System.out.println("Enter Admission Date :");
							String admission = sc.nextLine();
							std.setUsn(usn1);
							std.setFirstName(firstname);
							std.setLastName(lastname);
							std.setEmail(email);
							std.setPhoneNumber(phno);
							std.setAge(age);
							std.setGender(gender);
							std.setSem(sem);
							std.setDepartment(dept);
							std.setGpa(cgpa);
							std.setAdmissionDate(admission);
							found=true;
							System.out.println("Student Updated successfully");
							saveToFile(student);
							break;
						}
					}
					if(!found)
					{
						System.out.println("Student Not Found");
					}
					break;
			case 3: System.out.println("Enter Student Usn to Delete Student");
					String usn2 = sc.nextLine();
					boolean deletefound = false;
					Iterator<Student> iterator = student.iterator();
					while(iterator.hasNext())
					{
						Student std = iterator.next();
						if(std.getUsn().equalsIgnoreCase(usn2))
						{
							iterator.remove();
							deletefound = true;
							System.out.println("Deleted successfully");
							saveToFile(student);
							break;
						}
					}
					if(!deletefound)
					{
						System.out.println("Not found");
					}
					break;
			case 4:	System.out.println("Enter the USN to Display The Details :");
					String usn3 = sc.nextLine();
					boolean found1 = false;
					Iterator<Student> iterator1 = student.iterator();
					while(iterator1.hasNext())
					{
						Student std = iterator1.next();
						if(std.getUsn().equalsIgnoreCase(usn3))
						{
								System.out.println("Student found");
								System.out.println("USN : "+std.getUsn());
								System.out.println("First-Name : "+std.getFirstName());
								System.out.println("Last-Name : "+std.getLastName());
								System.out.println("Email : "+ std.getEmail());
								System.out.println("Phone Number : "+std.getPhoneNumber());
								System.out.println("Age : "+std.getAge());
								System.out.println("Gender : "+std.getGender());
								System.out.println("Semester : "+std.getSem());
								System.out.println("Department : "+std.getDepartment());
								System.out.println("CGPA : "+std.getGpa());
								System.out.println("Admission : "+std.getAdmissionDate());
								found1 = true;
								break;
						}
					}
					if(!found1)
					{
						System.out.println("Not found");
					}
					break;
			case 5: System.out.println("View all Students");
					if(student.isEmpty())
					{
						System.out.println("No Students found");
					}
					else
					{
						for(Student std : student)
						{
							std.displayAll();
						}
					}
					break;
			case 6 : System.out.println("Exiting..............");
					return;
			default : System.out.println("Invalid choice entered");		
					
					
			}
			
		}
	}
}
