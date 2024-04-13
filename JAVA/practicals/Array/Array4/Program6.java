import java.util.*;
        class Array6{
                public static void main(String[] args){
                        Scanner sc =new Scanner(System.in);
                        System.out.print("Enter size of your array ");
                        int size =sc.nextInt();
                        char arr[] = new char[size];
                        System.out.print("Enter elements of Array : ");
                        for(int i = 0;i<size;i++){
                                arr[i]=sc.next().charAt(0);
			}
			int cntv=0;
			int cntc=0;
			for(int j =0;j<size;j++){
				if(arr[j]=='a' || arr[j]=='A' || arr[j]=='e' || arr[j]=='E' || arr[j]=='i' || arr[j]=='I' || arr[j]=='o' || arr[j]=='O' || arr[j]=='u' ||  arr[j]=='U'){
				cntv++;
				
				}
				else{
				cntc++;
				}
			}
			System.out.println("Vowels : " +cntv);
			System.out.println("Consonants : " +cntc);
		}
	}
