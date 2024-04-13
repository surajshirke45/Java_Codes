import java.util.*;
class Program3{
        public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                System.out.print("enter number of rows : ");
                int row = sc.nextInt();
		char ch ='A';
                for(int i =1;i<=row;i++){
                char ch1=ch;
                for(int j =1;j<=i;j++){
                System.out.print(ch1++ +" ");

                }
		ch++;
                System.out.println();

                }


        }


}
