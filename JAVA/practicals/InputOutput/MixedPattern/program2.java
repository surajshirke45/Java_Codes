import java.util.*;
class Program2{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter number of rows : ");
	int row = sc.nextInt();
	int ch = 64+row;
	for(int i =1;i<=row;i++){
		int num =row+i-1;


		for(int j=1;j<=row;j++){
			System.out.print((char)ch+"" + num-- +" ");
		
		}
	
		System.out.println();
	}
	}




}
