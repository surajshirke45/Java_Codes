import java.io.*;
class Program5{
        public static void main(String[] args)throws IOException{
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Enter a Number : ");
                int num = Integer.parseInt(br.readLine());
                
                int fact= 1;
                while(num>=1){
			fact = fact*num;
			num--;
                        
                                


                }
                System.out.println("Factorial is " +fact);
               

            





        }


}
