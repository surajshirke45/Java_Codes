import java.util.*;

class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int row=sc.nextInt();
		int num=row;
		int num1=65;

		for(int i=row;i>=1;i--){
			int num2=num1;	
			for(int j=1;j<=num;j++){
				if(i%2==1 ){
					if(j%2==0){
						System.out.print(num2++ +"\t");
					}else{
						System.out.print((char)num2++ +"\t");
					}
			       }else{
					if(j%2!=0){
						System.out.print(num2++ +"\t");
					}else{
						System.out.print((char)num2++ +"\t");
					}
				}
				
			}
			num--;
			num1++;
			System.out.println();
		}
	}
}
