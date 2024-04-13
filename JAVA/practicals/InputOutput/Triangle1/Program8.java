import java.util.*;

class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int row=sc.nextInt();
		int num=row;
		int num1=1;
		for(int i=1;i<=row;i++){
			int num2=num1;
			for(int j=1;j<=num;j++){
				System.out.print(num2++ + "\t");
			}
			num--;
			num1++;
			System.out.println();
		}
	
	}
}
