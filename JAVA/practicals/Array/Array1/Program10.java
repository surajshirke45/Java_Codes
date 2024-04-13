import java.io.*;
class Demo{
        public static void main(String[] args)throws IOException{
                BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Enter Size of array:");
                int size=Integer.parseInt(br.readLine());
                int arr[]=new int[size];
                System.out.print("Enter array elements:");
                for(int i=0;i<arr.length;i++){
                        arr[i]=Integer.parseInt(br.readLine());
                }
                int sum=0;
                for(int i=0;i<arr.length;i++){
                        if(arr[i]%2==1){
                                sum+=arr[i];
                        }
                }
                System.out.print("Sum of odd array elements:"+sum);
        }
}
