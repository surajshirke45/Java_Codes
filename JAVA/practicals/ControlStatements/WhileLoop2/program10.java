class Program10{
	public static void main(String[] args){
		long num = 9307922405L;
		long sum = 0L;

		while(num!=10){
			long temp = num%10;
			sum+=temp;
			num/=10;
		
		
		}
		System.out.println("Sum is : " +sum);
	}


}
