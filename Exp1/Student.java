
public class Student
{
	public static void main(String[] args) {
		int x=5;
		int y=7;
		int z=3;
		
		Maths a1 = new Maths();
		a1.area(x,y);
		a1.area(x);
		a1.area(y);
		a1.area(y,z);
	}
	public static class Maths{
	    void area(int x,int y){
	        System.out.println("Area of Rectangle");
	        System.out.println(x*y); 
	        System.out.println("\n");
	    }
	    void area(int x){
	        System.out.println("Area of Square is ");
	        System.out.println(x*x); 
	        System.out.println("\n");
	    }
	    
	}
}
