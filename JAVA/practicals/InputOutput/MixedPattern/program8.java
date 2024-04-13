import java.util.*;
class Program8{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter number of rows: ");
int rows = sc.nextInt();
char ch=(char)((rows*(rows+1))/2+64);
for(int i=1;i<=rows;i++){
for(int j=1;j<=rows-i+1;j++){
System.out.print(ch-- + " ");



}

System.out.println();
}












}

}
