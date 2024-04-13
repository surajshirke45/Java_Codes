class Program9{
        public static void main(String[] args){
                int num = 214367689;
                int codd = 0;
		int ceven = 0;
                while(num!=0){
			int temp = num%10;
			if(temp%2==1){
				codd++;
			}
			else{
			ceven++;
			}
                        
                        num/=10;


                }
                System.out.println("Odd Count : " +codd);

                System.out.println("Even Count : " +ceven);


        }


}
