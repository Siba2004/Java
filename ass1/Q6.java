//Write a Java Program to reverse a given number.
class Q6{
	public static void main(String[] args) {
		int num=1432426,rev=0,temp=num,ld;
		while(num!=0){
			ld=num%10;
			rev=rev*10+ld;
			num/=10;
		}
		System.out.println("Reverse of "+temp+" is "+rev);
	}
}