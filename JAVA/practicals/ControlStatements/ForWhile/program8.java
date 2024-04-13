class WhileProgram8{
        public static void main(String[] args){
                int num = 256985;
                int pro = 1;
                while(num!=0){
                int rem=num%10;
                if(rem%2==1){
                pro = pro*rem;





                }


                num/=10;
                }

                System.out.println("Product of odd digits: " +pro);




        }

}
