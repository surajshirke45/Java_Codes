import java.util.*;
class Program10{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter number of rows: ");
int rows = sc.nextInt();
long num =45632985632l;
long rev =0l;
while(num>0){
long rem=num%10;
rev =rev*10+rem;
num/=10;

}
while(rev>0){
long rem =rev%10;
rev/=10;
if(rem%2==1){
System.out.print(rem*rem + ", ");

}

}



}


}
