import java.util.*;
class Array{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter array elements:");
		int prod=1;
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
			if(i%2==1){
				prod*=arr[i];
			}
		}
		System.out.println("product of odd array elements:"+prod);
	}
}
		


