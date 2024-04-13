import java.util.*;
class Program9{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter number of rows: ");
int rows = sc.nextInt();
int y=1;
for(int i=rows;i>=1;i--){
char ch=(char)(i+64);
for(int j =1;j<=i;j++){
if(y%2==1){
System.out.print(j + " ");



}
else{
System.out.print(ch-- + " ");
}
}
System.out.println();

}


}}
