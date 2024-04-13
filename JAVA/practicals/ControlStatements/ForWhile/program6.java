class WhileProgram6{
        public static void main(String[] args){
               int num=234;
	       int pro =1;
                while(num!=0){
                int rem=num%10;
		pro =pro*rem;
                


                num/=10;
                }
		System.out.println(pro);




        }

}
