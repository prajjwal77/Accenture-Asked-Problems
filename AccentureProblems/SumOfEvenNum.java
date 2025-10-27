package AccentureProblems;

public class SumOfEvenNum {
	public static int solution(int[] arr) {
		int sum =0;
		for(int num : arr) {
			if(num%2 == 0) {
				sum += num;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};
		System.out.println("Sum of Even no. : "+solution(arr));
	}
}
