import java.util.*;
        class Array7{
                public static void main(String[] args){
                        Scanner sc =new Scanner(System.in);
                        System.out.print("Enter size of your array ");
                        int size =sc.nextInt();
                        char arr[] = new char[size];
                        System.out.print("Enter elements of Array : ");
                        for(int i = 0;i<size;i++){
                                arr[i]=sc.next().charAt(0);
			}
			for(int j =0;j<size;j++){
				if(arr[j]>90){
					arr[j]=(char)(arr[j]-32);
					System.out.print(arr[j] +" ");
				}
				else{
					System.out.print(arr[j] +" ");
				}
			
			}
		}
	}
