package constructors;
		//What is Constructor
		//To initialize the class members(properties)
		//Rules
		//1)The constructor name should be a class name
		//2)No Return type in constructors
		//Types of Constructors
		//1)default constructor
		//2)Parameterized constructor
		//Note: when ever the class is instantiated then automatically the constructor should call

public class Employee {
	public static void main(String[] args) {
		Emp emp=new Emp();//default Constructor
		Emp emp1=new Emp(101,"SrinivasaRao","UIDeveloper","Ongole"); //Parmeterized constructors
		emp.showEmployee();
		emp1.showEmployee();
		emp.setEmpData(200, "Rajesh", "FullStackDeveloper", "Chennai");
		emp.showEmployee();
	}

}
