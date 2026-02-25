package inherits;

public class Child extends Father {
int code;
String name;
	public Child(/*int gcode,String gname,*/int fcode,String fname,int code,String name) {
		super(/*gcode,gname,*/fcode,fname);
		this.code=code;
		this.name=name;
	}
	public void showFamilyDetails()
	{
//		System.out.println("Grand Father Code :" + gcode);
//		System.out.println("Grand Father Name :" + gname);
		System.out.println("Father Code :" + fcode);
		System.out.println("Father Name :" + fname);
		System.out.println("Child Code :" + code);
		System.out.println("Child Name :" + name);
		
	}

}
