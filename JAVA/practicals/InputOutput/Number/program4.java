import java.io.*;
class Program4{
        public static void main(String[] args)throws IOException{
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Enter a Number : ");
                int num = Integer.parseInt(br.readLine());
                int count = 0;
                int temp = 1;
                while(temp<=num){
                        if(num%temp==0){
                                System.out.print(temp +" ");
                                count++;

                        }
                        temp++;


                }
                System.out.println();
                System.out.println("count is " +count);

                if(count!=2){
                        System.out.println( num+ " is a composite number");

                }
                else{
                        System.out.println(num+ " is not a composite number");
                }





        }


}
