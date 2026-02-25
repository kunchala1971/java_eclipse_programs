package hirarchical;

public class Child2 extends Parent {

		int code2;
		String name2;
			public Child2(int fcode,String fname,int code2,String name2) {
				super(fcode,fname);
				this.code2=code2;
				this.name2=name2;
			}
			public void showDetails()
			{
				System.out.println("Father Code:" + pcode);
				System.out.println("Father Name :" + pname);
				System.out.println("Child 2 Code:" + code2);
				System.out.println("Child 2 Name:" + name2);
			}
}
