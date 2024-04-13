import java.util.*;
class Array{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
	        System.out.print("Enter size of array:");
		int size=sc.nextInt();
		int arr1[]=new int[size];
		System.out.println("Enter Elements:");
		for(int i=0;i<arr1.length;i++){
			arr1[i]=sc.nextInt();
		}
		System.out.println("Enter number you want to search:");
		int num=sc.nextInt();
		for(int i=0;i<arr1.length;i++){
			if(arr1[i]==num){
				System.out.println(num+" found at index "+i);

				
			}
		}
	}
}



