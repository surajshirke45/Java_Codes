import java.util.*;
class Program7{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter number of rows: ");
int rows = sc.nextInt();
int x =2;
for(int i = 1;i<=rows;i++){
for(int j=1;j<=rows-i+1;j++){
System.out.print(x + " ");
x+=2;

}
System.out.println();
}

}
}
