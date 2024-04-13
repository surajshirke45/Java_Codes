import java.util.*;
class Program6{
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows : ");
        int row = sc.nextInt();
	for(int i=row;i>=1;i--){
	int x =64+row;
	
	for(int j =1;j<row-i+1;j++){
		if(i%2==1){
		System.out.print((char)x++ +" ");

		
		}
		else{
		System.out.print("a");
		}
	
	
	
	
	
	}
	
	
	}




	}
}

