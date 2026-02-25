package constructors;

public class Emp {
int code;
String name;
String designation;
String city;
//OverLoading the constructor
//default Constructor
public Emp()
{
	this.code=100;
	this.name="Bhargavi";
	this.designation="Backend Developer";
	this.city="Banglore";
}
//Parameterized constructor
public Emp(int code,String name,String designation,String city)
{
	this.code=code;
	this.name=name;
	this.designation=designation;
	this.city=city;
}
public void setEmpData(int code,String name,String designation,String city)
{
	this.code=code;
	this.name=name;
	this.designation=designation;
	this.city=city;
}
public  void showEmployee()
{
	System.out.println("Code :" + this.code);
	System.out.println("Name:" + this.name);
	System.out.println("Designation:" +this.designation);
	System.out.println("City:" +this.city);
	
	}
}
