import java.util.*;
        class Array8{
                public static void main(String[] args){
                        Scanner sc =new Scanner(System.in);
                        System.out.print("Enter size of your array ");
                        int size =sc.nextInt();
                        char arr[] = new char[size];
                        System.out.print("Enter elements of Array : ");
                        for(int i = 0;i<size;i++){
                                arr[i]=sc.next().charAt(0);
			}
			System.out.println("enter char to check : ");
			char ch =sc.next().charAt(0);
			int cnt=0;
			for(int j=0;j<size;j++){
				if(arr[j]==ch){
				cnt++;
			}
			}
			System.out.println(ch+ " occurs " +cnt+" times in our array");

		}
	}


