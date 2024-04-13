import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of Array:");
		int size=sc.nextInt();
		int age[]=new int[size];
		for(int i=0;i<size;i++){
			System.out.print("Enter age:");
			age[i]=sc.nextInt();
		}
		for(int i=0;i<size;i++){
			
				System.out.println(age[i]);
			
		}
		System.out.println();
	}
}
