package PRACTICEPROGRAMSARRAYS;

public class Findlargestele {
	public static void main(String[] args) {
		int[] arr = {25, 10, 85, 40, 60};
		int largest=arr[0];

		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		System.out.println(largest);
	}
}