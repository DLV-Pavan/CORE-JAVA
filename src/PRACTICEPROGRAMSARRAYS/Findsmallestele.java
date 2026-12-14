package PRACTICEPROGRAMSARRAYS;

public class Findsmallestele {
	public static void main(String[] args) {
		int arr[]= {25,10,85,40,60};
		int smallest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		System.out.println(smallest);
	}

}
