import java.util.*;
class Array{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int arr[]={2,6,2,7,8,9,2};
		System.out.print("Specific number:");
		int num=sc.nextInt();
		int cnt=0;
		for(int i=0;i<arr.length;i++){
			if(arr[i]==num)
				cnt++;
		}
		if(cnt>0)
			System.out.println("Number "+num+" occured"+cnt+" times in an array");
		else
			System.out.println("num "+num+" not found in array");
	}
}

