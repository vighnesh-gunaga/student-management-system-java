package student;

class Student {
	
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private int age;
	private String gender;
	private int sem;
	private String department;
	private double gpa;
	private String admissionDate;
	public Student(String usn, String firstName, String lastName, String email, String phoneNumber, int age,
			String gender, int sem, String department, double gpa, String admissionDate) {
		super();
		this.usn = usn;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.age = age;
		this.gender = gender;
		this.sem = sem;
		this.department = department;
		this.gpa = gpa;
		this.admissionDate = admissionDate;
	}
	
	private String usn;
	public String getUsn() {
		return usn;
	}
	public void setUsn(String usn) {
		this.usn = usn;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getSem() {
		return sem;
	}
	public void setSem(int sem) {
		this.sem = sem;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getGpa() {
		return gpa;
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	public String getAdmissionDate() {
		return admissionDate;
	}
	public void setAdmissionDate(String admissionDate) {
		this.admissionDate = admissionDate;
	}
	public void displayAll() {
		System.out.println("Student found");
		System.out.println("USN : "+usn);
		System.out.println("First-Name : "+firstName);
		System.out.println("Last-Name : "+lastName);
		System.out.println("Email : "+ email);
		System.out.println("Phone Number : "+phoneNumber);
		System.out.println("Age : "+age);
		System.out.println("Gender : "+gender);
		System.out.println("Semester : "+sem);
		System.out.println("Department : "+department);
		System.out.println("CGPA : "+gpa);
		System.out.println("Admission : "+admissionDate);
		System.out.println();
		
	}
	
	
}
