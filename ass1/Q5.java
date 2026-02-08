//Write a Java Program to count the number of digits in a given number.
class Q5{
	public static void main(String[] args) {
		int num=137542,count=0;
		while(num!=0){
			num=num/10;
			count++;
		}
		System.out.println("Number of digit in the given number is "+count);
	}
}