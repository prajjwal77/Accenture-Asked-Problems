package AccentureProblems;

public class ExponentialProblem {
	//TC: O(log n)
	public static int solution(int n,int p) {
		int result =0, finalResult =0;
		if(p == 1) 
			return n;
		else {
			result = solution(n, p/2);
			finalResult = result*result;
		}
		
		if(p%2==0) {
			return finalResult;
		}
		else {
			return n*finalResult;
		}
		
	}
	public static void main(String[] args) {
		int num =3;
		int pow = 2;
		System.out.println("Result : " + solution(num,pow));
	}
}
