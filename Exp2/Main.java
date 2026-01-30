
public class Main
{
	public static void main(String[] args) {
		int x=5;
		String y="Aman";
		double z=89.5;
		
		stu s1 = new stu();
		stu s2 = new stu(x,y,z);
		System.out.printf("Student Details 1:\n");
		System.out.printf("Roll no = %d\n",s1.rollno);
		System.out.printf("Name = %s\n",s1.Name);
		System.out.printf("Marks = %.2f\n",s1.Marks);
		
		System.out.println("Student Details 2: (Parameterized)");
		System.out.printf("Roll no = %d\n",s2.rollno);
		System.out.printf("Name = %s\n",s2.Name);
		System.out.printf("Marks = %.2f\n",s2.Marks);
		
		
	}
	public static class stu{
	    int rollno;
	    String Name;
	    double Marks;
	    
	    stu(){
	        rollno=3;
	        Name = "Sam";
	        Marks = 88;
	    }
	    stu(int x,String y,double z){
	        rollno=x;
	        Name = y;
	        Marks = z;
	    }
	}
}
