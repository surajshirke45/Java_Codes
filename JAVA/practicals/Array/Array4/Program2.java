import java.util.*;
class Array2{
        public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                System.out.print("Enter size of your array : ");
                int size = sc.nextInt();
                int arr[] = new int[size];
                System.out.print("Enter array elements : ");
                for(int i=0;i<size;i++){
                        arr[i]=sc.nextInt();
                }
		int min =arr[0];
		int max =arr[0];
		for(int i=0;i<size;i++){
			if(arr[i]>max){
				max =arr[i];


			}
			else if(arr[i]<min){
				min =arr[i];
			}
		
		}
		max-=min;
               System.out.println("Differencer between min and max is " +max);

        }

}
