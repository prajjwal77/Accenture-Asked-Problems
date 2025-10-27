package AccentureProblems;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CountVowelsInParagraph {
	public static String solution(String str) {
		String vowels = "AEIOU";
		TreeMap<Character, Integer> map = new TreeMap<>();
		for (char v : vowels.toCharArray()) {
			map.put(v, 0);
		}
		for (char ch : str.toCharArray()) {
			if (map.containsKey(ch)) {
				map.put(ch, map.getOrDefault(ch, 0) + 1);
			}
		}
		//System.out.println(map);
		char vowel = 0;
		int maxCount = 0;
		for(char ch : vowels.toCharArray()) {
			if(maxCount < map.get(ch)) {
				maxCount =  map.get(ch);
					vowel =  ch;
			}
		}
		
		if(maxCount!=0) {
			return vowel+":"+maxCount;
		}else {
			return "No vowels founds";
		}
	}

	public static void main(String[] args) {
		String str = "THIS IS NOT AN INTEGER VALUE";
		System.out.println("Max occurance of vowel : "+solution(str));
		
	}
}
