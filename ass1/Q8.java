/*Write a Java Program to find the sum of the following series –
+ 1/1 + 1/2 + 1/3 + ........ + 1/n */
class Q8{
	public static void main(String[] args) {
		int num=24;
		float sum=0;
		for(int i=1;i<=num;i++){
			sum+=1/i;
			System.out.print("+ "+1+"/"+i+" ");
		}
		System.out.println(" = "+sum);
	}
}