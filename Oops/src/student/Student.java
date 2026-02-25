package student;
//import student.StudentDetails;

public class Student {

	public static void main(String[] args) {
		StudentDetails studentdetails=new StudentDetails();
//		studentdetails.setStudentData(100, "SrinivasaRao", "Python", "Ongole");
//		studentdetails.showStudentData();
		studentdetails.code=100;
		studentdetails.name="SrinivasRao";
		studentdetails.course="Python";
		studentdetails.city="Ongole";
		System.out.println("Code:" + studentdetails.code)	;
		System.out.println("Name:" + studentdetails.name)	;
		System.out.println("Course:" + studentdetails.course)	;
		System.out.println("City:" + studentdetails.city)	;
	}

}