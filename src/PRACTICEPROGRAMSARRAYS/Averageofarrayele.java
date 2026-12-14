package PRACTICEPROGRAMSARRAYS;

public class Averageofarrayele {
	public static void main(String[] args) {
		int sum=0;
		int avg = 0;
		int arr[]= {10,20,30,40,50};
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			avg=sum/arr.length;
		}
		System.out.println("sum : "+sum);
		System.out.println("Average of array elements:" + avg);
	}

}
