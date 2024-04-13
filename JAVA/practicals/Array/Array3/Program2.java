import java.util.*;
class Array{
	public static void main(String args[]){
		int arr[]={1,5,9,8,7,6};
		Scanner sc=new Scanner(System.in);
		System.out.print("Specific number:");
		int num=sc.nextInt();
		for(int i=0;i<arr.length;i++){
			if(arr[i]==num){
				System.out.println("num "+num+" first occured at index:"+i);
			}
		}
	}
}
				
		
