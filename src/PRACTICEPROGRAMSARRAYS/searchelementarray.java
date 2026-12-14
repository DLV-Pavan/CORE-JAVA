package PRACTICEPROGRAMSARRAYS;

public class searchelementarray {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int search = 30;
		int count=0;
			for(int i=0;i<arr.length;i++) {
			if(arr[i] == search) {
				count++;
				break;
			}
			}
				if(count>0) {
				System.out.println("Element found");
			}
			else {
				System.out.println("Element not found");
			}
		}
	}

