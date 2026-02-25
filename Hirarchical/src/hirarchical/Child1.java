package hirarchical;

public class Child1 extends Parent {
int code1;
String name1;
	public Child1(int fcode,String fname,int code1,String name1) {
		super(fcode,fname);
		this.code1=code1;
		this.name1=name1;
	}
public void showDetails()
{
	System.out.println("Father Code:" + pcode);
	System.out.println("Father Name :" + pname);
	System.out.println("Child 1 Code:" + code1);
	System.out.println("Child 1 Name:" + name1);
}
}
