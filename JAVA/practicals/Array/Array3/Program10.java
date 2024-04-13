import java.util.*;
        class Array{
                public static void main(String[] args){
                Scanner sc =new Scanner(System.in);
                System.out.print("Enter size of array : ");
                int size = sc.nextInt();
                int arr[] =new int[size];
                System.out.print("enter elements of array :");
                for(int i=0;i<size;i++){
                        arr[i]=sc.nextInt();

                }int pro=1;
                for(int j =0;j<size;j++){
                        int cnt =0;
                        for(int x=1;x<=arr[j];x++){
                        if(arr[j]%x==0){
                                cnt++;
                        }
                        }
                if(cnt<=2){
                        System.out.print(arr[j] +" ");
			pro*=arr[j];
                }
		
                }
		System.out.print("product is " +pro);

                }
}
