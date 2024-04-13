class WhileProgram9{
        public static void main(String[] args){
                int num = 2469185;
                int sum = 0;
                while(num!=0){
                int rem=num%10;
                if(rem%2==1){
                sum = sum+(rem*rem);





                }


                num/=10;
                }

                System.out.println("Sum of odd digits: " +sum);




        }

}
