package AccentureProblems;

public class ConsecutiveWin {
	public static  int findSolution(int[] arr, int n) {
		int count =0;
		int max =0;
		for(int num : arr) {
			if(num == 1) {
				count++;
				max= Math.max(max, count);
			}
			else {
				count =0;
			}
		}
		return max;
	}
	public static void main(String[] args) {
		int[] arr = {1,1,0,0,1,1,1};
		int gamePlayed =6;
		int[] arr2 = {1,0,1,1,0,1};
		int games =6;
		System.out.println("Result : "+findSolution(arr,gamePlayed) );
		System.out.println("Result : "+findSolution(arr2,games) );
		
	}
}
