//Write a Java Program to find the largest of three numbers.
class Q4{
	public static void main(String[] args) {
		int x=10,y=40,z=20;
		if(x>y && x>z){
			System.out.println(x+" is grater");
		}else if(y>x && y>z){
			System.out.println(y+" is grater");
		}else{
			System.out.println(z+" is grater");
		}
	}
}