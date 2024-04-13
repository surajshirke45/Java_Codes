import java.util.*;
        class Array4{
                public static void main(String[] args){
                        Scanner sc =new Scanner(System.in);
                        System.out.print("Enter size of your array ");
                        int size =sc.nextInt();
                        int arr[] = new int[size];
                        System.out.print("Enter elements of Array : ");
                        for(int i = 0;i<size;i++){
                                arr[i]=sc.nextInt();
			}
			System.out.print("enter num to check : ");
				int num =sc.nextInt();
			int cnt =0;
			for(int j=0;j<size;j++){
				if(arr[j]==num){
				cnt++;
				}
			}
			if(cnt==2){
				System.out.print("num occurs 2 times");
			}
			else{
			System.out.print("num occurs more than 2 times");
			}

		}
	}


		




