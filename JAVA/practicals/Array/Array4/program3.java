import java.util.*;
        class Array3{
                public static void main(String[] args){
                        Scanner sc =new Scanner(System.in);
                        System.out.print("Enter size of your array ");
                        int size =sc.nextInt();
                        int arr[] = new int[size];
                        System.out.print("Enter elements of Array : ");
                        for(int i = 0;i<size;i++){
                                arr[i]=sc.nextInt();
			}

			int max =arr[0];
			for(int j=0;j<size;j++){
				if(arr[j]>max){
					max=arr[j];
				}
			
			
			}
			int max2=0;
			for(int i=0;i<size;i++){
				if(arr[i]>=max2 && arr[i]<max){
				max2=arr[i];
			
			}
			}System.out.println("Second maximun elements in array is " +max2);

		}
	}
						
