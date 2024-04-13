class WhileProgram10{
        public static void main(String[] args){
                int num = 9367924;
                int sum = 0;
		int sum1 =0;
                while(num!=0){
                int rem=num%10;
                if(rem%2==1){
                sum = sum+rem;
		}
		else{
		sum1 =sum1+rem;
		}


                num/=10;
                }

                System.out.println("Sum of odd digits: " +sum);

                System.out.println("Sum of even digits: " +sum1);




        }

}
