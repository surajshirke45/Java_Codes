class Array{
	public static void main(String[] args){
		int arr[]={4,5,7,9,10};

		for(int i=0;i<arr.length;i++){
			int cnt=0;
			for(int j=1;j<arr[i];j++){
				if(arr[i]%arr[j]==0){
					cnt++;
				}
					
			}
			if(cnt>2){
				System.out.print(arr[i]+" ");
			}
		}
		System.out.println();
	}
}
