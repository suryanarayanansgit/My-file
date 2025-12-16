package interviews;

import java.util.Arrays;

public class Array_prblm_01 {
	
	
	//find the largest number in tthe given arrays
	
	public static void main(String [] args) {
/*	
	int arr[]= {5,89,69,4,56,12};
	
	int max=arr[0];
	for(int i=0;i<arr.length;i++)
	{
		if(max<=arr[i]) {
			max=arr[i];
		}
		
		
	}
	
	System.out.println(max);
	*/
		
		
		
		//find second largest number 
		
/*		int arr[]= {155,65,98,906,34,5,277,654,98,36,14};
		int frst_max= arr[0];
		for (int e:arr) { // first max and second max
			
			if(frst_max<e) {
				frst_max=e;
				
			}
		}
		
		System.out.println("first maximun"+"\t"+ frst_max);
		
		int snd_max=-1;
		for(int i=0;i<arr.length;i++) {
			if(snd_max<arr[i] && frst_max>arr[i]) {
				snd_max=arr[i];
			}
		}
	//	
		System.out.println("Second maximun"+"\t"+ snd_max);
*/
		
		// reverse an array 
		
		
		int arr[] = {56,22,32,12,67,89,41,31};
	/*	
		int size = arr.length ;
		int temp []=new int [size];
		int k=0;
		for(int i = arr.length-1;i>=0;i--) {
			
			temp[k]=arr[i];
			k++;
			
		}
	
		System.out.println(Arrays.toString(temp));
		
		
		*/
		//or 
		//reverse an array in dif way
		int temp=0;
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			
			temp=arr[i];
			arr[j]=temp;
			j++;
		}
		
		System.out.println(Arrays.toString(arr));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		}
	
		
	
}
