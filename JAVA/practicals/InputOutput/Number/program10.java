import java.io.*;
class Program10{
        public static void main(String[] args)throws IOException{
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Enter a Number : ");
                int num = Integer.parseInt(br.readLine());
                int temp = num;
                int rev = 0;
                while(num>0){
                        int rem = num%10;
                        rev = rev*10+rem;
                        num/=10;




                }
                System.out.println(rev);
                if(temp==rev){
                        System.out.println("Given number is a palindrome");

                }
                else{
                        System.out.println("Given number is not a palindrome");

                }




        }


}
