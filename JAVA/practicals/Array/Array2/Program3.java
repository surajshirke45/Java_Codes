import java.util.*;
class Array{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size:");
		int size=sc.nextInt();
		char arr[]=new char[size];
		System.out.println("Enter elements:");
		for(int i=0;i<arr.length;i++){
			arr[i]=sc.next().charAt(0);
		}
	/*	for(int i=0;i<arr.length;i++){
			if(arr[i]=='a'||arr[i]=='A'||arr[i]=='e'||arr[i]=='E'||arr[i]=='i'||arr[i]=='I'||arr[i]=='o'||arr[i]=='O' || arr[i]=='u'||arr[i]=='U'){
				System.out.println("vowel "+arr[i]+" found at index "+i);
			}
		}
		for(int i=0;i<arr.length;i++){	
			char ch=arr[i];
			if(ch=='a' || ch=='A' || ch=='e' ||ch=='E' || ch=='i' || ch=='I' || ch=='o' || ch=='O' || ch=='u' || ch=='U'){
				System.out.println("vowel "+arr[i]+" found at index "+i);
			}
		}*/
		for(int i=0;i<arr.length;i++){
			if((arr[i]=='a') ||( arr[i]=='A') ||( arr[i]=='e') ||(arr[i]=='E') ||( arr[i]=='i') ||( arr[i]=='I') ||( arr[i]=='o') ||( arr[i]=='O') ||( arr[i]=='u') ||( arr[i]=='U')){
				System.out.println("vowel "+arr[i]+" found at index "+i);
			}
		}
	}
}
