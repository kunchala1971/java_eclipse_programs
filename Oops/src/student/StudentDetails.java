package student;

public class StudentDetails
{
//	private int code;
//	private String name;
//	private String course;
//	private String city;
	 int code;
	 String name;
	 String course;
	 String city;
	public void setStudentData(int code,String name,String course,String city)
	{
		this.code=code;
		this.name=name;
		this.course=course;
		this.city=city;
		
	}
	public void showStudentData()
	{
	System.out.println("Code:" + this.code)	;
	System.out.println("Name:" + this.name)	;
	System.out.println("Course:" + this.course)	;
	System.out.println("City:" + this.city)	;
	
	}
	
}
