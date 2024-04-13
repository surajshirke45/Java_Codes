class WhileProgram3{
        public static void main(String[] args){
                int num = 436780521;
                while(num!=0){
                int rem=num%10;
                if(rem%2==0 || rem%3==0){


                System.out.println("Number divisible by 2 or 3 are : " +rem);



                }


                num/=10;
                }




        }

}
